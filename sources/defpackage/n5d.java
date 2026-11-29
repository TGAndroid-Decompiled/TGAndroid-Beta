package defpackage;

import android.view.WindowInsets;
public class n5d extends m5d {
    public gs5 o;
    public gs5 p;
    public gs5 q;

    public n5d(t5d t5dVar, WindowInsets windowInsets) {
        super(t5dVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public gs5 h() {
        gs5 gs5Var = this.p;
        if (gs5Var == null) {
            gs5 c = gs5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return gs5Var;
    }

    @Override
    public gs5 j() {
        gs5 gs5Var = this.o;
        if (gs5Var == null) {
            gs5 c = gs5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return gs5Var;
    }

    @Override
    public gs5 l() {
        gs5 gs5Var = this.q;
        if (gs5Var == null) {
            gs5 c = gs5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return gs5Var;
    }

    @Override
    public t5d m(int i, int i2, int i3, int i4) {
        return t5d.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(gs5 gs5Var) {
    }
}
