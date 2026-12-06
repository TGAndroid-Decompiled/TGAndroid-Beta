package defpackage;

import android.view.WindowInsets;
public class tad extends sad {
    public uu5 o;
    public uu5 p;
    public uu5 q;

    public tad(zad zadVar, WindowInsets windowInsets) {
        super(zadVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public uu5 h() {
        uu5 uu5Var = this.p;
        if (uu5Var == null) {
            uu5 c = uu5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return uu5Var;
    }

    @Override
    public uu5 j() {
        uu5 uu5Var = this.o;
        if (uu5Var == null) {
            uu5 c = uu5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return uu5Var;
    }

    @Override
    public uu5 l() {
        uu5 uu5Var = this.q;
        if (uu5Var == null) {
            uu5 c = uu5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return uu5Var;
    }

    @Override
    public zad m(int i, int i2, int i3, int i4) {
        return zad.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(uu5 uu5Var) {
    }
}
