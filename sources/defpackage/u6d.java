package defpackage;

import android.view.WindowInsets;
public class u6d extends t6d {
    public os5 o;
    public os5 p;
    public os5 q;

    public u6d(a7d a7dVar, WindowInsets windowInsets) {
        super(a7dVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public os5 h() {
        os5 os5Var = this.p;
        if (os5Var == null) {
            os5 c = os5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return os5Var;
    }

    @Override
    public os5 j() {
        os5 os5Var = this.o;
        if (os5Var == null) {
            os5 c = os5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return os5Var;
    }

    @Override
    public os5 l() {
        os5 os5Var = this.q;
        if (os5Var == null) {
            os5 c = os5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return os5Var;
    }

    @Override
    public a7d m(int i, int i2, int i3, int i4) {
        return a7d.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(os5 os5Var) {
    }
}
