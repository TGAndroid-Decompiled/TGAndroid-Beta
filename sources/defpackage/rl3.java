package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class rl3 extends FrameLayout {
    public static final int M = 0;
    public qb9 E;
    public boolean F;
    public ik3 G;
    public dm3 H;
    public boolean I;
    public final sj3 J;
    public final sj3 K;
    public final sl3 L;
    public ol3 a;
    public xp b;
    public tj3 c;
    public xj3 d;
    public jy5 e;
    public ql3 f;
    public int h;
    public wj3 n;
    public e07 r;
    public int s;
    public byte w;
    public mn4 x;
    public rj3 y;

    public rl3(sl3 sl3Var, Context context) {
        super(context);
        this.L = sl3Var;
        this.J = new sj3(this, (byte) 1);
        this.K = new sj3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        if (i != 0 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        if (!sl3.V0(this.L)) {
            sj3 sj3Var = this.K;
            if (z) {
                pl.r(sj3Var);
                this.a.setItemAnimator(this.y);
                sj3Var.run();
            } else if (this.I) {
            } else {
                this.I = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                pl.f3(sj3Var, 36L);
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
        rl3 rl3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            sl3 sl3Var = this.L;
            if (sl3Var.j3 && (rl3Var = sl3Var.f0[0]) == this) {
                sl3Var.A0.j(Math.abs(rl3Var.getTranslationX()) / sl3Var.f0[0].getMeasuredWidth(), sl3Var.f0[1].h);
            }
            sl3.a0(sl3Var).g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            sl3.Z(this.L).g();
        }
        super.setTranslationY(f);
    }
}
