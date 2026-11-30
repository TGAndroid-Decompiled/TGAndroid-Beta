package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class fk3 extends FrameLayout {
    public static final int M = 0;
    public w99 E;
    public boolean F;
    public vi3 G;
    public rk3 H;
    public boolean I;
    public final fi3 J;
    public final fi3 K;
    public final gk3 L;
    public ck3 a;
    public kp b;
    public gi3 c;
    public ki3 d;
    public pw5 e;
    public ek3 f;
    public int h;
    public ji3 n;
    public my6 r;
    public int s;
    public byte w;
    public ul4 x;
    public ei3 y;

    public fk3(gk3 gk3Var, Context context) {
        super(context);
        this.L = gk3Var;
        this.J = new fi3(this, (byte) 1);
        this.K = new fi3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        if (i != 0 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        if (!gk3.U0(this.L)) {
            fi3 fi3Var = this.K;
            if (z) {
                hl.r(fi3Var);
                this.a.setItemAnimator(this.y);
                fi3Var.run();
            } else if (this.I) {
            } else {
                this.I = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                hl.e3(fi3Var, 36L);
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
        fk3 fk3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            gk3 gk3Var = this.L;
            if (gk3Var.j3 && (fk3Var = gk3Var.f0[0]) == this) {
                gk3Var.A0.j(Math.abs(fk3Var.getTranslationX()) / gk3Var.f0[0].getMeasuredWidth(), gk3Var.f0[1].h);
            }
            gk3.Z(gk3Var).g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            gk3.Y(this.L).g();
        }
        super.setTranslationY(f);
    }
}
