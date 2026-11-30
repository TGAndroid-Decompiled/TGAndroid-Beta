package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class ck3 extends FrameLayout {
    public static final int M = 0;
    public q89 E;
    public boolean F;
    public si3 G;
    public pk3 H;
    public boolean I;
    public final ci3 J;
    public final ci3 K;
    public final dk3 L;
    public zj3 a;
    public kp b;
    public di3 c;
    public hi3 d;
    public mv5 e;
    public bk3 f;
    public int h;
    public gi3 n;
    public lx6 r;
    public int s;
    public byte w;
    public pl4 x;
    public bi3 y;

    public ck3(dk3 dk3Var, Context context) {
        super(context);
        this.L = dk3Var;
        this.J = new ci3(this, (byte) 1);
        this.K = new ci3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        if (i != 0 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        if (!dk3.U0(this.L)) {
            ci3 ci3Var = this.K;
            if (z) {
                gl.r(ci3Var);
                this.a.setItemAnimator(this.y);
                ci3Var.run();
            } else if (this.I) {
            } else {
                this.I = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                gl.e3(ci3Var, 36L);
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        ((FrameLayout.LayoutParams) this.a.getLayoutParams()).bottomMargin = 0;
        super.onMeasure(i, i2);
    }

    @Override
    public void setTranslationX(float f) {
        ck3 ck3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            dk3 dk3Var = this.L;
            if (dk3Var.j3 && (ck3Var = dk3Var.f0[0]) == this) {
                dk3Var.A0.j(Math.abs(ck3Var.getTranslationX()) / dk3Var.f0[0].getMeasuredWidth(), dk3Var.f0[1].h);
            }
            dk3.Y(dk3Var).g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            dk3.X(this.L).g();
        }
        super.setTranslationY(f);
    }
}
