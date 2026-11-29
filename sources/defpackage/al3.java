package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class al3 extends FrameLayout {
    public static final int M = 0;
    public x89 E;
    public boolean F;
    public qj3 G;
    public ml3 H;
    public boolean I;
    public final aj3 J;
    public final aj3 K;
    public final bl3 L;
    public xk3 a;
    public kq b;
    public bj3 c;
    public fj3 d;
    public hw5 e;
    public zk3 f;
    public int h;
    public ej3 n;
    public ey6 r;
    public int s;
    public byte w;
    public xl4 x;
    public zi3 y;

    public al3(bl3 bl3Var, Context context) {
        super(context);
        this.L = bl3Var;
        this.J = new aj3(this, (byte) 1);
        this.K = new aj3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        if (i != 0 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        if (!bl3.V0(this.L)) {
            aj3 aj3Var = this.K;
            if (z) {
                hm.r(aj3Var);
                this.a.setItemAnimator(this.y);
                aj3Var.run();
            } else if (this.I) {
            } else {
                this.I = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                hm.d3(aj3Var, 36L);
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
        al3 al3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            bl3 bl3Var = this.L;
            if (bl3Var.j3 && (al3Var = bl3Var.f0[0]) == this) {
                bl3Var.A0.j(Math.abs(al3Var.getTranslationX()) / bl3Var.f0[0].getMeasuredWidth(), bl3Var.f0[1].h);
            }
            bl3.a0(bl3Var).g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            bl3.Z(this.L).g();
        }
        super.setTranslationY(f);
    }
}
