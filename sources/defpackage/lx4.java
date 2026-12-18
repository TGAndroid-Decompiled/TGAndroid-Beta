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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;
public final class lx4 extends FrameLayout {
    public final RectF a;
    public final FragmentContextView b;

    public lx4(FragmentContextView fragmentContextView, Context context) {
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
        jo joVar = fragmentContextView.m0;
        if (fragmentContextView.a0 == 4 && fragmentContextView.k0) {
            int M2 = cm.M(24.0f) + ((int) Math.ceil(joVar.c()));
            if (M2 != fragmentContextView.i0) {
                LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M2, 0.0f, new int[]{-10121218, -6983683}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                fragmentContextView.g0 = linearGradient;
                fragmentContextView.f0.setShader(linearGradient);
                fragmentContextView.i0 = M2;
            }
            bg2 groupCall = fragmentContextView.n.getGroupCall();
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
            fragmentContextView.h0.reset();
            fragmentContextView.h0.postTranslate((-fragmentContextView.i0) * 0.7f * f, 0.0f);
            fragmentContextView.g0.setLocalMatrix(fragmentContextView.h0);
            int measuredWidth = (getMeasuredWidth() - M2) - cm.M(10.0f);
            float f2 = measuredWidth;
            float M3 = cm.M(10.0f);
            RectF rectF = this.a;
            rectF.set(f2, M3, measuredWidth + M2, cm.M(28.0f) + M);
            canvas.save();
            float a = fragmentContextView.n0.a(0.1f);
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas.translate(f2, M3);
            RectF rectF2 = cm.P;
            rectF2.set(0.0f, 0.0f, M2, cm.M(28.0f));
            canvas.drawRoundRect(rectF2, cm.M(16.0f), cm.M(16.0f), fragmentContextView.f0);
            canvas.translate(cm.M(12.0f), cm.M(6.0f));
            joVar.setBounds(0, 0, cm.q.x, cm.M(16.0f));
            joVar.draw(canvas);
            canvas.restore();
        }
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        t12 t12Var;
        bg2 groupCall;
        int i;
        int i2;
        FragmentContextView fragmentContextView = this.b;
        if (fragmentContextView.a0 == 4 && fragmentContextView.k0 && fragmentContextView.n0 != null) {
            boolean contains = this.a.contains(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                fragmentContextView.n0.c(contains);
            } else if (motionEvent.getAction() == 2) {
                if (!contains) {
                    fragmentContextView.n0.c(false);
                }
            } else if (motionEvent.getAction() == 1) {
                if (contains) {
                    kx4 kx4Var = fragmentContextView.p0;
                    e eVar = fragmentContextView.h;
                    if (eVar != null && (t12Var = fragmentContextView.n) != null && (groupCall = t12Var.getGroupCall()) != null && groupCall.b != null) {
                        if (fragmentContextView.V0 != 0) {
                            eVar.getConnectionsManager().cancelRequest(fragmentContextView.V0, true);
                            fragmentContextView.V0 = 0;
                        }
                        TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
                        togglegroupcallstartsubscription.call = groupCall.h(groupCall.a);
                        TLRPC.GroupCall groupCall2 = groupCall.b;
                        boolean z = !fragmentContextView.l0;
                        fragmentContextView.l0 = z;
                        groupCall2.schedule_start_subscribed = z;
                        togglegroupcallstartsubscription.subscribed = z;
                        fragmentContextView.V0 = eVar.getConnectionsManager().sendRequest(togglegroupcallstartsubscription, null);
                        if (fragmentContextView.o0) {
                            cm.r(kx4Var);
                            fragmentContextView.o0 = false;
                        }
                        kx4Var.run();
                        d51 b0 = d51.b0(eVar);
                        if (fragmentContextView.l0) {
                            i = 2131624205;
                            i2 = 2131748462;
                        } else {
                            i = 2131624204;
                            i2 = 2131748463;
                        }
                        xv2.v(null, i2, b0, i, 36);
                    }
                }
                fragmentContextView.n0.c(false);
            } else if (motionEvent.getAction() == 3) {
                fragmentContextView.n0.c(false);
            }
        } else {
            v61 v61Var = fragmentContextView.n0;
            if (v61Var != null) {
                v61Var.c(false);
            }
        }
        v61 v61Var2 = fragmentContextView.n0;
        if ((v61Var2 != null && v61Var2.i) || super.dispatchTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override
    public final void invalidate() {
        super.invalidate();
        FragmentContextView fragmentContextView = this.b;
        de0 de0Var = fragmentContextView.e0;
        if (de0Var != null && de0Var.getVisibility() == 0) {
            fragmentContextView.e0.invalidate();
        }
    }

    @Override
    public final boolean verifyDrawable(Drawable drawable) {
        if (drawable != this.b.m0 && !super.verifyDrawable(drawable)) {
            return false;
        }
        return true;
    }
}
