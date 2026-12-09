package defpackage;

import android.view.WindowInsets;
public class mbd extends lbd {
    public yv5 o;
    public yv5 p;
    public yv5 q;

    public mbd(sbd sbdVar, WindowInsets windowInsets) {
        super(sbdVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public yv5 h() {
        yv5 yv5Var = this.p;
        if (yv5Var == null) {
            yv5 c = yv5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return yv5Var;
    }

    @Override
    public yv5 j() {
        yv5 yv5Var = this.o;
        if (yv5Var == null) {
            yv5 c = yv5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return yv5Var;
    }

    @Override
    public yv5 l() {
        yv5 yv5Var = this.q;
        if (yv5Var == null) {
            yv5 c = yv5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return yv5Var;
    }

    @Override
    public sbd m(int i, int i2, int i3, int i4) {
        return sbd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(yv5 yv5Var) {
    }
}
