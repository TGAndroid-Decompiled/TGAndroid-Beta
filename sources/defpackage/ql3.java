package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.e;
public final class ql3 extends FrameLayout {
    public static final int M = 0;
    public pb9 E;
    public boolean F;
    public hk3 G;
    public cm3 H;
    public boolean I;
    public final rj3 J;
    public final rj3 K;
    public final rl3 L;
    public nl3 a;
    public wp b;
    public sj3 c;
    public wj3 d;
    public hy5 e;
    public pl3 f;
    public int h;
    public vj3 n;
    public d07 r;
    public int s;
    public byte w;
    public kn4 x;
    public qj3 y;

    public ql3(rl3 rl3Var, Context context) {
        super(context);
        this.L = rl3Var;
        this.J = new rj3(this, (byte) 1);
        this.K = new rj3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        if (i != 0 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        if (!((e) this.L).isPaused) {
            rj3 rj3Var = this.K;
            if (z) {
                ol.r(rj3Var);
                this.a.setItemAnimator(this.y);
                rj3Var.run();
            } else if (this.I) {
            } else {
                this.I = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                ol.e3(rj3Var, 36L);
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
        ql3 ql3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            rl3 rl3Var = this.L;
            if (rl3Var.j3 && (ql3Var = rl3Var.f0[0]) == this) {
                rl3Var.A0.j(Math.abs(ql3Var.getTranslationX()) / rl3Var.f0[0].getMeasuredWidth(), rl3Var.f0[1].h);
            }
            ((e) rl3Var).glassEngine.g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            ((e) this.L).glassEngine.g();
        }
        super.setTranslationY(f);
    }
}
