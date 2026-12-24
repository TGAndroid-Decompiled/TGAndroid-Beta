package defpackage;

import android.view.WindowInsets;
public class lqd extends kqd {
    public b36 o;
    public b36 p;
    public b36 q;

    public lqd(rqd rqdVar, WindowInsets windowInsets) {
        super(rqdVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public b36 h() {
        b36 b36Var = this.p;
        if (b36Var == null) {
            b36 c = b36.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return b36Var;
    }

    @Override
    public b36 j() {
        b36 b36Var = this.o;
        if (b36Var == null) {
            b36 c = b36.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return b36Var;
    }

    @Override
    public b36 l() {
        b36 b36Var = this.q;
        if (b36Var == null) {
            b36 c = b36.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return b36Var;
    }

    @Override
    public rqd m(int i, int i2, int i3, int i4) {
        return rqd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(b36 b36Var) {
    }
}
