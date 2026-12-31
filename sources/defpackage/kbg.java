package defpackage;

import android.view.WindowInsets;
public class kbg extends jbg {
    public ut5 o;
    public ut5 p;
    public ut5 q;

    public kbg(qbg qbgVar, WindowInsets windowInsets) {
        super(qbgVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public ut5 h() {
        ut5 ut5Var = this.p;
        if (ut5Var == null) {
            ut5 c = ut5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return ut5Var;
    }

    @Override
    public ut5 j() {
        ut5 ut5Var = this.o;
        if (ut5Var == null) {
            ut5 c = ut5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return ut5Var;
    }

    @Override
    public ut5 l() {
        ut5 ut5Var = this.q;
        if (ut5Var == null) {
            ut5 c = ut5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return ut5Var;
    }

    @Override
    public qbg m(int i, int i2, int i3, int i4) {
        return qbg.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(ut5 ut5Var) {
    }
}
