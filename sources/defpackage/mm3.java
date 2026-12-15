package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class mm3 extends FrameLayout {
    public static final int M = 0;
    public ef9 E;
    public boolean F;
    public dl3 G;
    public ym3 H;
    public boolean I;
    public final nk3 J;
    public final nk3 K;
    public final nm3 L;
    public jm3 a;
    public kq b;
    public ok3 c;
    public sk3 d;
    public w06 e;
    public lm3 f;
    public int h;
    public rk3 n;
    public h27 r;
    public int s;
    public byte w;
    public oo4 x;
    public mk3 y;

    public mm3(nm3 nm3Var, Context context) {
        super(context);
        this.L = nm3Var;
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
        if (!nm3.V0(this.L)) {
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
                bm.g3(nk3Var, 36L);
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
        mm3 mm3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            nm3 nm3Var = this.L;
            if (nm3Var.j3 && (mm3Var = nm3Var.f0[0]) == this) {
                nm3Var.A0.j(Math.abs(mm3Var.getTranslationX()) / nm3Var.f0[0].getMeasuredWidth(), nm3Var.f0[1].h);
            }
            nm3.b0(nm3Var).g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            nm3.a0(this.L).g();
        }
        super.setTranslationY(f);
    }
}
