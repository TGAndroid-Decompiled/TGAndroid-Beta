package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class bn3 extends FrameLayout {
    public q4b H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public long M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public boolean R;
    public final ipb S;
    public float T;
    public float U;
    public aj9 V;
    public tm3 W;
    public boolean a;
    public final float a0;
    public int b;
    public boolean b0;
    public boolean c;
    public boolean c0;
    public boolean d;
    public boolean d0;
    public iy0 e;
    public final io e0;
    public TLRPC.User f;
    public final to3 f0;
    public TLRPC.Chat h;
    public final le0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final le0 w;
    public boolean x;
    public final FrameLayout y;

    public bn3(to3 to3Var, Context context) {
        super(context);
        boolean z;
        this.f0 = to3Var;
        this.n = new le0((z6c) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new le0((z6c) null);
        this.x = true;
        ipb ipbVar = new ipb(null, true);
        this.S = ipbVar;
        this.T = 1.0f;
        this.U = 1.0f;
        this.a0 = 1.0f;
        this.e0 = new io(this, 0L, 350L, k93.h);
        if (to3Var.b == 1) {
            z = true;
        } else {
            z = false;
        }
        ipbVar.o = z;
        ipbVar.D = true;
        imageReceiver.N0 = true;
        imageReceiver.C1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.R) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, eff.c(-2.0f, -1));
        imageReceiver.p0(cn.M(48.0f) / 2);
        imageReceiver2.p0(cn.M(48.0f) / 2);
    }

    public void setClipInParent(boolean z) {
        if (getParent() != null) {
            ((ViewGroup) getParent()).setClipChildren(z);
        }
        if (getParent() != null && getParent().getParent() != null && getParent().getParent().getParent() != null) {
            ((ViewGroup) getParent().getParent().getParent()).setClipChildren(z);
        }
    }

    public final void b() {
        int textColor;
        q4b q4bVar = new q4b(getContext());
        this.H = q4bVar;
        q4bVar.setTypeface(cn.o());
        this.H.setGravity(17);
        this.H.setTextSize(11);
        q4b q4bVar2 = this.H;
        textColor = this.f0.getTextColor();
        q4bVar2.setTextColor(textColor);
        v28.i(this.H);
        this.H.setMaxLines(1);
        this.y.addView(this.H, eff.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.p0(cn.M(48.0f) / 2);
        this.s.p0(cn.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        int i;
        to3 to3Var = this.f0;
        Paint paint = to3Var.L;
        int i2 = to3Var.b;
        Paint paint2 = to3Var.K;
        uob uobVar = to3Var.s;
        Drawable drawable = to3Var.c;
        if (this.J && !uobVar.J(this.I) && Utilities.x(uobVar.E(this.I))) {
            float M = f + cn.M(16.0f);
            float M2 = f2 + cn.M(16.0f);
            paint2.setColor(d7c.q1(f3, to3Var.f(d7c.Ql)));
            if (i2 == 0) {
                paint.setColor(d7c.q1(f3, to3Var.f(d7c.m8)));
            } else {
                paint.setColor(d7c.q1(f3, to3Var.f(d7c.G8)));
            }
            canvas.drawCircle(M, M2, cn.M(11.0f), paint);
            canvas.drawCircle(M, M2, cn.M(9.0f), paint2);
            if (i2 == 0) {
                i = d7c.m8;
            } else {
                i = d7c.G8;
            }
            int f4 = to3Var.f(i);
            if (f4 != to3Var.e) {
                to3Var.e = f4;
                drawable.setColorFilter(new PorterDuffColorFilter(f4, PorterDuff.Mode.MULTIPLY));
            }
            drawable.setAlpha((int) (f3 * 255.0f));
            drawable.setBounds((int) (M - (drawable.getIntrinsicWidth() / 2.0f)), (int) (M2 - (drawable.getIntrinsicHeight() / 2.0f)), (int) ((drawable.getIntrinsicWidth() / 2.0f) + M), (int) ((drawable.getIntrinsicHeight() / 2.0f) + M2));
            drawable.draw(canvas);
        }
    }

    public final void d(float f, float f2, float f3, boolean z) {
        float i;
        int i2;
        int i3 = (this.N > f ? 1 : (this.N == f ? 0 : -1));
        to3 to3Var = this.f0;
        if (i3 != 0 || this.O != f2 || 0.0f != f3 || this.c0 != z) {
            this.c0 = z;
            this.N = f;
            this.O = f2;
            invalidate();
            to3Var.h.invalidate();
        }
        if (this.R) {
            i = 0.0f;
        } else {
            i = 1.0f - Utilities.i(to3Var.R / to3Var.F0, 1.0f, 0.0f);
        }
        this.U = i;
        float f4 = i * this.T;
        FrameLayout frameLayout = this.y;
        frameLayout.setAlpha(f4);
        if (f4 > 0.0f) {
            i2 = 0;
        } else {
            i2 = 4;
        }
        frameLayout.setVisibility(i2);
    }

    @Override
    public final void dispatchDraw(android.graphics.Canvas r31) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn3.dispatchDraw(android.graphics.Canvas):void");
    }

    public float getCy() {
        float M = cn.M(26.33f);
        return cn.V1(cn.M(5.0f), (a.getCurrentActionBarHeight() - M) / 2.0f, this.f0.g0) + (cn.V1(cn.M(48.0f), M, this.N) / 2.0f);
    }

    @Override
    public final void invalidate() {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            to3 to3Var = this.f0;
            vm3 vm3Var = to3Var.r;
            if (parent == vm3Var) {
                vm3Var.invalidate();
            } else {
                to3Var.invalidate();
            }
        }
        super.invalidate();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.H();
        this.s.H();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.J();
        this.s.J();
        this.S.g();
        iy0 iy0Var = this.e;
        if (iy0Var != null) {
            iy0Var.a();
            this.e = null;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.R) {
            i3 = cn.M(70.0f);
        } else {
            i3 = this.f0.Q;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(81.0f), 1073741824));
    }

    public void setCrossfadeTo(long j) {
        boolean z;
        TLRPC.User user;
        if (this.M != j) {
            this.M = j;
            if (j != -1) {
                z = true;
            } else {
                z = false;
            }
            this.L = z;
            ImageReceiver imageReceiver = this.s;
            if (z) {
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i2 = this.f0.f;
                if (i > 0) {
                    TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(j));
                    this.f = b2;
                    this.h = null;
                    user = b2;
                } else {
                    TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-j));
                    this.h = O0;
                    this.f = null;
                    user = O0;
                }
                if (user != null) {
                    le0 le0Var = this.w;
                    le0Var.o(user);
                    imageReceiver.T(user, le0Var, null);
                    return;
                }
                return;
            }
            imageReceiver.f();
        }
    }

    public void setDialogId(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn3.setDialogId(long):void");
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        ipb ipbVar = this.S;
        if (z && ipbVar.H == null) {
            ipbVar.H = new t71(this, 1.5f, 5.0f);
        }
        t71 t71Var = ipbVar.H;
        if (t71Var != null) {
            t71Var.c(z);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.R || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            to3 to3Var = this.f0;
            vm3 vm3Var = to3Var.r;
            if (parent == vm3Var) {
                vm3Var.invalidate();
            }
            to3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
