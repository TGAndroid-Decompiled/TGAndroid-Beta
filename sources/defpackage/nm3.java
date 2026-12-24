package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class nm3 extends FrameLayout {
    public static final int M = 0;
    public fh9 E;
    public boolean F;
    public dl3 G;
    public ym3 H;
    public boolean I;
    public final nk3 J;
    public final nk3 K;
    public final om3 L;
    public km3 a;
    public kq b;
    public ok3 c;
    public sk3 d;
    public m16 e;
    public mm3 f;
    public int h;
    public rk3 n;
    public q37 r;
    public int s;
    public byte w;
    public po4 x;
    public mk3 y;

    public nm3(om3 om3Var, Context context) {
        super(context);
        this.L = om3Var;
        this.J = new nk3(this, (byte) 1);
        this.K = new nk3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        if (i != 0 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        if (!om3.V0(this.L)) {
            nk3 nk3Var = this.K;
            if (z) {
                bm.r(nk3Var);
                this.a.setItemAnimator(this.y);
                nk3Var.run();
            } else if (this.I) {
            } else {
                this.I = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                bm.h3(nk3Var, 36L);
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
        nm3 nm3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            om3 om3Var = this.L;
            if (om3Var.j3 && (nm3Var = om3Var.f0[0]) == this) {
                om3Var.A0.j(Math.abs(nm3Var.getTranslationX()) / om3Var.f0[0].getMeasuredWidth(), om3Var.f0[1].h);
            }
            om3.a0(om3Var).g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            om3.Z(this.L).g();
        }
        super.setTranslationY(f);
    }
}
