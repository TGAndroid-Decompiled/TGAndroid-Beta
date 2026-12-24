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
public final class jj3 extends FrameLayout {
    public xxa E;
    public long F;
    public boolean G;
    public boolean H;
    public boolean I;
    public long J;
    public float K;
    public float L;
    public float M;
    public float N;
    public boolean O;
    public final lib P;
    public float Q;
    public float R;
    public hd9 S;
    public bj3 T;
    public final float U;
    public boolean V;
    public boolean W;
    public boolean a;
    public boolean a0;
    public int b;
    public final gn b0;
    public boolean c;
    public final cl3 c0;
    public boolean d;
    public sw0 e;
    public TLRPC.User f;
    public TLRPC.Chat h;
    public final ad0 n;
    public final ImageReceiver r;
    public final ImageReceiver s;
    public final ad0 w;
    public boolean x;
    public final FrameLayout y;

    public jj3(cl3 cl3Var, Context context) {
        super(context);
        boolean z;
        this.c0 = cl3Var;
        this.n = new ad0((k0c) null);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.r = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(this);
        this.s = imageReceiver2;
        this.w = new ad0((k0c) null);
        this.x = true;
        lib libVar = new lib(null, true);
        this.P = libVar;
        this.Q = 1.0f;
        this.R = 1.0f;
        this.U = 1.0f;
        this.b0 = new gn(this, 0L, 350L, a73.h);
        if (cl3Var.b == 1) {
            z = true;
        } else {
            z = false;
        }
        libVar.o = z;
        libVar.D = true;
        imageReceiver.K0 = true;
        imageReceiver.z1 = true;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.y = frameLayout;
        frameLayout.setClipChildren(false);
        if (!this.O) {
            setClipChildren(false);
        }
        b();
        addView(frameLayout, o6f.c(-2.0f, -1));
        imageReceiver.o0(bm.M(48.0f) / 2);
        imageReceiver2.o0(bm.M(48.0f) / 2);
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
        xxa xxaVar = new xxa(getContext());
        this.E = xxaVar;
        xxaVar.setTypeface(bm.o());
        this.E.setGravity(17);
        this.E.setTextSize(11);
        xxa xxaVar2 = this.E;
        textColor = this.c0.getTextColor();
        xxaVar2.setTextColor(textColor);
        xw7.i(this.E);
        this.E.setMaxLines(1);
        this.y.addView(this.E, o6f.d(-1, -2.0f, 0, 1.0f, 0.0f, 1.0f, 0.0f));
        this.r.o0(bm.M(48.0f) / 2);
        this.s.o0(bm.M(48.0f) / 2);
    }

    public final void c(Canvas canvas, float f, float f2, float f3) {
        int i;
        cl3 cl3Var = this.c0;
        Paint paint = cl3Var.I;
        int i2 = cl3Var.b;
        Paint paint2 = cl3Var.H;
        yhb yhbVar = cl3Var.s;
        Drawable drawable = cl3Var.c;
        if (this.G && !yhbVar.J(this.F) && Utilities.x(yhbVar.E(this.F))) {
            float M = f + bm.M(16.0f);
            float M2 = f2 + bm.M(16.0f);
            paint2.setColor(p0c.p1(f3, cl3Var.f(p0c.Ql)));
            if (i2 == 0) {
                paint.setColor(p0c.p1(f3, cl3Var.f(p0c.m8)));
            } else {
                paint.setColor(p0c.p1(f3, cl3Var.f(p0c.G8)));
            }
            canvas.drawCircle(M, M2, bm.M(11.0f), paint);
            canvas.drawCircle(M, M2, bm.M(9.0f), paint2);
            if (i2 == 0) {
                i = p0c.m8;
            } else {
                i = p0c.G8;
            }
            int f4 = cl3Var.f(i);
            if (f4 != cl3Var.e) {
                cl3Var.e = f4;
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
        int i3 = (this.K > f ? 1 : (this.K == f ? 0 : -1));
        cl3 cl3Var = this.c0;
        if (i3 != 0 || this.L != f2 || 0.0f != f3 || this.W != z) {
            this.W = z;
            this.K = f;
            this.L = f2;
            invalidate();
            cl3Var.h.invalidate();
        }
        if (this.O) {
            i = 0.0f;
        } else {
            i = 1.0f - Utilities.i(cl3Var.O / cl3Var.C0, 1.0f, 0.0f);
        }
        this.R = i;
        float f4 = i * this.Q;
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj3.dispatchDraw(android.graphics.Canvas):void");
    }

    public float getCy() {
        float M = bm.M(26.33f);
        return bm.V1(bm.M(5.0f), (a.getCurrentActionBarHeight() - M) / 2.0f, this.c0.d0) + (bm.V1(bm.M(48.0f), M, this.K) / 2.0f);
    }

    @Override
    public final void invalidate() {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            cl3 cl3Var = this.c0;
            dj3 dj3Var = cl3Var.r;
            if (parent == dj3Var) {
                dj3Var.invalidate();
            } else {
                cl3Var.invalidate();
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
        this.P.g();
        sw0 sw0Var = this.e;
        if (sw0Var != null) {
            sw0Var.a();
            this.e = null;
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3;
        if (this.O) {
            i3 = bm.M(70.0f);
        } else {
            i3 = this.c0.N;
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(81.0f), 1073741824));
    }

    public void setCrossfadeTo(long j) {
        boolean z;
        TLRPC.User user;
        if (this.J != j) {
            this.J = j;
            if (j != -1) {
                z = true;
            } else {
                z = false;
            }
            this.I = z;
            ImageReceiver imageReceiver = this.s;
            if (z) {
                int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                int i2 = this.c0.f;
                if (i > 0) {
                    TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(j));
                    this.f = Z1;
                    this.h = null;
                    user = Z1;
                } else {
                    TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-j));
                    this.h = M0;
                    this.f = null;
                    user = M0;
                }
                if (user != null) {
                    ad0 ad0Var = this.w;
                    ad0Var.o(user);
                    imageReceiver.S(user, ad0Var, null);
                    return;
                }
                return;
            }
            imageReceiver.f();
        }
    }

    public void setDialogId(long r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj3.setDialogId(long):void");
    }

    @Override
    public void setPressed(boolean z) {
        super.setPressed(z);
        lib libVar = this.P;
        if (z && libVar.H == null) {
            libVar.H = new b61(this, 1.5f, 5.0f);
        }
        b61 b61Var = libVar.H;
        if (b61Var != null) {
            b61Var.c(z);
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (this.O || (this.a && getParent() != null)) {
            ViewParent parent = getParent();
            cl3 cl3Var = this.c0;
            dj3 dj3Var = cl3Var.r;
            if (parent == dj3Var) {
                dj3Var.invalidate();
            }
            cl3Var.invalidate();
        }
        super.invalidate(i, i2, i3, i4);
    }
}
