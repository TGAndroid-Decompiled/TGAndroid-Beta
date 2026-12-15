package defpackage;

import android.view.WindowInsets;
public class hdd extends gdd {
    public uw5 o;
    public uw5 p;
    public uw5 q;

    public hdd(ndd nddVar, WindowInsets windowInsets) {
        super(nddVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public uw5 h() {
        uw5 uw5Var = this.p;
        if (uw5Var == null) {
            uw5 c = uw5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return uw5Var;
    }

    @Override
    public uw5 j() {
        uw5 uw5Var = this.o;
        if (uw5Var == null) {
            uw5 c = uw5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return uw5Var;
    }

    @Override
    public uw5 l() {
        uw5 uw5Var = this.q;
        if (uw5Var == null) {
            uw5 c = uw5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return uw5Var;
    }

    @Override
    public ndd m(int i, int i2, int i3, int i4) {
        return ndd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(uw5 uw5Var) {
    }
}
