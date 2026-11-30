package defpackage;

import android.view.WindowInsets;
public class c5d extends b5d {
    public lr5 o;
    public lr5 p;
    public lr5 q;

    public c5d(i5d i5dVar, WindowInsets windowInsets) {
        super(i5dVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public lr5 h() {
        lr5 lr5Var = this.p;
        if (lr5Var == null) {
            lr5 c = lr5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return lr5Var;
    }

    @Override
    public lr5 j() {
        lr5 lr5Var = this.o;
        if (lr5Var == null) {
            lr5 c = lr5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return lr5Var;
    }

    @Override
    public lr5 l() {
        lr5 lr5Var = this.q;
        if (lr5Var == null) {
            lr5 c = lr5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return lr5Var;
    }

    @Override
    public i5d m(int i, int i2, int i3, int i4) {
        return i5d.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(lr5 lr5Var) {
    }
}
