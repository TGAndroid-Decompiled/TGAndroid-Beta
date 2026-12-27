package defpackage;

import android.view.WindowInsets;
public class q9f extends p9f {
    public t26 o;
    public t26 p;
    public t26 q;

    public q9f(w9f w9fVar, WindowInsets windowInsets) {
        super(w9fVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public t26 h() {
        t26 t26Var = this.p;
        if (t26Var == null) {
            t26 c = t26.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return t26Var;
    }

    @Override
    public t26 j() {
        t26 t26Var = this.o;
        if (t26Var == null) {
            t26 c = t26.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return t26Var;
    }

    @Override
    public t26 l() {
        t26 t26Var = this.q;
        if (t26Var == null) {
            t26 c = t26.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return t26Var;
    }

    @Override
    public w9f m(int i, int i2, int i3, int i4) {
        return w9f.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(t26 t26Var) {
    }
}
