package defpackage;

import android.view.WindowInsets;
public class jdd extends idd {
    public vw5 o;
    public vw5 p;
    public vw5 q;

    public jdd(pdd pddVar, WindowInsets windowInsets) {
        super(pddVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public vw5 h() {
        vw5 vw5Var = this.p;
        if (vw5Var == null) {
            vw5 c = vw5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return vw5Var;
    }

    @Override
    public vw5 j() {
        vw5 vw5Var = this.o;
        if (vw5Var == null) {
            vw5 c = vw5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return vw5Var;
    }

    @Override
    public vw5 l() {
        vw5 vw5Var = this.q;
        if (vw5Var == null) {
            vw5 c = vw5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return vw5Var;
    }

    @Override
    public pdd m(int i, int i2, int i3, int i4) {
        return pdd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(vw5 vw5Var) {
    }
}
