package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class am3 extends FrameLayout {
    public static final int M = 0;
    public le9 E;
    public boolean F;
    public rk3 G;
    public mm3 H;
    public boolean I;
    public final bk3 J;
    public final bk3 K;
    public final bm3 L;
    public xl3 a;
    public jq b;
    public ck3 c;
    public gk3 d;
    public c06 e;
    public zl3 f;
    public int h;
    public fk3 n;
    public z17 r;
    public int s;
    public byte w;
    public bo4 x;
    public ak3 y;

    public am3(bm3 bm3Var, Context context) {
        super(context);
        this.L = bm3Var;
        this.J = new bk3(this, (byte) 1);
        this.K = new bk3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        if (i != 0 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        if (!bm3.U0(this.L)) {
            bk3 bk3Var = this.K;
            if (z) {
                bm.r(bk3Var);
                this.a.setItemAnimator(this.y);
                bk3Var.run();
            } else if (this.I) {
            } else {
                this.I = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                bm.g3(bk3Var, 36L);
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
        am3 am3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            bm3 bm3Var = this.L;
            if (bm3Var.j3 && (am3Var = bm3Var.f0[0]) == this) {
                bm3Var.A0.j(Math.abs(am3Var.getTranslationX()) / bm3Var.f0[0].getMeasuredWidth(), bm3Var.f0[1].h);
            }
            bm3.a0(bm3Var).g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            bm3.Z(this.L).g();
        }
        super.setTranslationY(f);
    }
}
