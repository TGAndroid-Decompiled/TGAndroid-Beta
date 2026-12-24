package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_toggleGroupCallStartSubscription;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class pt4 extends FrameLayout {
    public final RectF a;
    public final FragmentContextView b;

    public pt4(FragmentContextView fragmentContextView, Context context) {
        super(context);
        this.b = fragmentContextView;
        this.a = new RectF();
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float f;
        int M;
        super.dispatchDraw(canvas);
        FragmentContextView fragmentContextView = this.b;
        e eVar = fragmentContextView.h;
        io ioVar = fragmentContextView.j0;
        if (fragmentContextView.U == 4 && fragmentContextView.h0) {
            int M2 = bm.M(24.0f) + ((int) Math.ceil(ioVar.c()));
            if (M2 != fragmentContextView.f0) {
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M2, 0.0f, new int[]{-10121218, -6983683}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                fragmentContextView.d0 = linearGradient;
                fragmentContextView.c0.setShader(linearGradient);
                fragmentContextView.f0 = M2;
            }
            ze2 groupCall = fragmentContextView.n.getGroupCall();
            if (eVar != null && groupCall != null && groupCall.k()) {
                long currentTimeMillis = (groupCall.b.schedule_date * 1000) - eVar.getConnectionsManager().getCurrentTimeMillis();
                f = 1.0f;
                if (currentTimeMillis >= 0) {
                    if (currentTimeMillis < 5000) {
                        f = 1.0f - (((float) currentTimeMillis) / 5000.0f);
                    } else {
                        f = 0.0f;
                    }
                }
                if (currentTimeMillis < 6000) {
                    invalidate();
                }
            } else {
                f = 0.0f;
            }
            fragmentContextView.e0.reset();
            fragmentContextView.e0.postTranslate((-fragmentContextView.f0) * 0.7f * f, 0.0f);
            fragmentContextView.d0.setLocalMatrix(fragmentContextView.e0);
            int measuredWidth = (getMeasuredWidth() - M2) - bm.M(10.0f);
            float f2 = measuredWidth;
            float M3 = bm.M(10.0f);
            RectF rectF = this.a;
            rectF.set(f2, M3, measuredWidth + M2, bm.M(28.0f) + M);
            canvas.save();
            float a = fragmentContextView.k0.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas.translate(f2, M3);
            RectF rectF2 = bm.P;
            rectF2.set(0.0f, 0.0f, M2, bm.M(28.0f));
            canvas.drawRoundRect(rectF2, bm.M(16.0f), bm.M(16.0f), fragmentContextView.c0);
            canvas.translate(bm.M(12.0f), bm.M(6.0f));
            ioVar.setBounds(0, 0, bm.q.x, bm.M(16.0f));
            ioVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        k02 k02Var;
        ze2 groupCall;
        int i;
        int i2;
        FragmentContextView fragmentContextView = this.b;
        if (fragmentContextView.U == 4 && fragmentContextView.h0 && fragmentContextView.k0 != null) {
            boolean contains = this.a.contains(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                fragmentContextView.k0.c(contains);
            } else if (motionEvent.getAction() == 2) {
                if (!contains) {
                    fragmentContextView.k0.c(false);
                }
            } else if (motionEvent.getAction() == 1) {
                if (contains) {
                    ot4 ot4Var = fragmentContextView.m0;
                    e eVar = fragmentContextView.h;
                    if (eVar != null && (k02Var = fragmentContextView.n) != null && (groupCall = k02Var.getGroupCall()) != null && groupCall.b != null) {
                        if (fragmentContextView.S0 != 0) {
                            eVar.getConnectionsManager().cancelRequest(fragmentContextView.S0, true);
                            fragmentContextView.S0 = 0;
                        }
                        TLMethod_phone_toggleGroupCallStartSubscription tLMethod_phone_toggleGroupCallStartSubscription = new TLMethod_phone_toggleGroupCallStartSubscription();
                        tLMethod_phone_toggleGroupCallStartSubscription.call = groupCall.h(groupCall.a);
                        TLRPC.GroupCall groupCall2 = groupCall.b;
                        boolean z = !fragmentContextView.i0;
                        fragmentContextView.i0 = z;
                        groupCall2.schedule_start_subscribed = z;
                        tLMethod_phone_toggleGroupCallStartSubscription.subscribed = z;
                        fragmentContextView.S0 = eVar.getConnectionsManager().sendRequest(tLMethod_phone_toggleGroupCallStartSubscription, null);
                        if (fragmentContextView.l0) {
                            bm.r(ot4Var);
                            fragmentContextView.l0 = false;
                        }
                        ot4Var.run();
                        j41 b0 = j41.b0(eVar);
                        if (fragmentContextView.i0) {
                            i = 2131624193;
                            i2 = 2131748449;
                        } else {
                            i = 2131624192;
                            i2 = 2131748450;
                        }
                        xu2.u(null, i2, b0, i, 36);
                    }
                }
                fragmentContextView.k0.c(false);
            } else if (motionEvent.getAction() == 3) {
                fragmentContextView.k0.c(false);
            }
        } else {
            b61 b61Var = fragmentContextView.k0;
            if (b61Var != null) {
                b61Var.c(false);
            }
        }
        b61 b61Var2 = fragmentContextView.k0;
        if ((b61Var2 != null && b61Var2.i) || super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        FragmentContextView fragmentContextView = this.b;
        sd0 sd0Var = fragmentContextView.b0;
        if (sd0Var != null && sd0Var.getVisibility() == 0) {
            fragmentContextView.b0.invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b.j0 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
