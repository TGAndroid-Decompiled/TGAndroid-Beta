package defpackage;

import android.view.WindowInsets;
public class ebd extends dbd {
    public xv5 o;
    public xv5 p;
    public xv5 q;

    public ebd(kbd kbdVar, WindowInsets windowInsets) {
        super(kbdVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public xv5 h() {
        xv5 xv5Var = this.p;
        if (xv5Var == null) {
            xv5 c = xv5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return xv5Var;
    }

    @Override
    public xv5 j() {
        xv5 xv5Var = this.o;
        if (xv5Var == null) {
            xv5 c = xv5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return xv5Var;
    }

    @Override
    public xv5 l() {
        xv5 xv5Var = this.q;
        if (xv5Var == null) {
            xv5 c = xv5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return xv5Var;
    }

    @Override
    public kbd m(int i, int i2, int i3, int i4) {
        return kbd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(xv5 xv5Var) {
    }
}
