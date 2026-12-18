package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
public final class ap3 extends FrameLayout {
    public static final int P = 0;
    public fm9 H;
    public boolean I;
    public rn3 J;
    public mp3 K;
    public boolean L;
    public final bn3 M;
    public final bn3 N;
    public final bp3 O;
    public xo3 a;
    public lq b;
    public cn3 c;
    public gn3 d;
    public e66 e;
    public zo3 f;
    public int h;
    public fn3 n;
    public f87 r;
    public int s;
    public byte w;
    public js4 x;
    public an3 y;

    public ap3(bp3 bp3Var, Context context) {
        super(context);
        this.O = bp3Var;
        this.M = new bn3(this, (byte) 1);
        this.N = new bn3(this, (byte) 2);
    }

    public final boolean a() {
        int i = this.s;
        if (i != 0 && i != 7 && i != 8) {
            return false;
        }
        return true;
    }

    public final void b(boolean z) {
        if (!bp3.c1(this.O)) {
            bn3 bn3Var = this.N;
            if (z) {
                cm.r(bn3Var);
                this.a.setItemAnimator(this.y);
                bn3Var.run();
            } else if (this.L) {
            } else {
                this.L = true;
                if (!this.y.k()) {
                    this.a.setItemAnimator(null);
                }
                cm.g3(bn3Var, 36L);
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
        ap3 ap3Var;
        if (getTranslationX() != f) {
            super.setTranslationX(f);
            bp3 bp3Var = this.O;
            if (bp3Var.m3 && (ap3Var = bp3Var.i0[0]) == this) {
                bp3Var.D0.j(Math.abs(ap3Var.getTranslationX()) / bp3Var.i0[0].getMeasuredWidth(), bp3Var.i0[1].h);
            }
            bp3.h0(bp3Var).g();
        }
    }

    @Override
    public void setTranslationY(float f) {
        if (getTranslationY() != f) {
            bp3.g0(this.O).g();
        }
        super.setTranslationY(f);
    }
}
