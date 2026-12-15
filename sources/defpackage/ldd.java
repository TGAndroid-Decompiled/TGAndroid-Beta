package defpackage;

import android.view.WindowInsets;
public class ldd extends kdd {
    public xw5 o;
    public xw5 p;
    public xw5 q;

    public ldd(rdd rddVar, WindowInsets windowInsets) {
        super(rddVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public xw5 h() {
        xw5 xw5Var = this.p;
        if (xw5Var == null) {
            xw5 c = xw5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return xw5Var;
    }

    @Override
    public xw5 j() {
        xw5 xw5Var = this.o;
        if (xw5Var == null) {
            xw5 c = xw5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return xw5Var;
    }

    @Override
    public xw5 l() {
        xw5 xw5Var = this.q;
        if (xw5Var == null) {
            xw5 c = xw5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return xw5Var;
    }

    @Override
    public rdd m(int i, int i2, int i3, int i4) {
        return rdd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(xw5 xw5Var) {
    }
}
