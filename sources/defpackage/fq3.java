package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class fq3 extends FrameLayout {
    public static final int P = 0;
    public zn9 H;
    public boolean I;
    public wo3 J;
    public rq3 K;
    public boolean L;
    public final go3 M;
    public final go3 N;
    public final gq3 O;
    public cq3 a;
    public lr b;
    public ho3 c;
    public lo3 d;
    public m76 e;
    public eq3 f;
    public int h;
    public ko3 n;
    public r97 r;
    public int s;
    public byte w;
    public pt4 x;
    public fo3 y;

    public fq3(gq3 gq3Var, Context context) {
        super(context);
        this.O = gq3Var;
        this.M = new go3(this, (byte) 1);
        this.N = new go3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        if (i != 0 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        if (!gq3.c1(this.O)) {
            go3 go3Var = this.N;
            if (z) {
                cn.r(go3Var);
                this.a.setItemAnimator(this.y);
                go3Var.run();
            } else if (this.L) {
            } else {
                this.L = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                cn.h3(go3Var, 36L);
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
        fq3 fq3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            gq3 gq3Var = this.O;
            if (gq3Var.m3 && (fq3Var = gq3Var.i0[0]) == this) {
                gq3Var.D0.j(Math.abs(fq3Var.getTranslationX()) / gq3Var.i0[0].getMeasuredWidth(), gq3Var.i0[1].h);
            }
            gq3.h0(gq3Var).g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            gq3.g0(this.O).g();
        }
        super.setTranslationY(f);
    }
}
