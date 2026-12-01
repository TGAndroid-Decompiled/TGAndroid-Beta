package defpackage;

import android.view.WindowInsets;
public class v7d extends u7d {
    public kt5 o;
    public kt5 p;
    public kt5 q;

    public v7d(b8d b8dVar, WindowInsets windowInsets) {
        super(b8dVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public kt5 h() {
        kt5 kt5Var = this.p;
        if (kt5Var == null) {
            kt5 c = kt5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return kt5Var;
    }

    @Override
    public kt5 j() {
        kt5 kt5Var = this.o;
        if (kt5Var == null) {
            kt5 c = kt5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return kt5Var;
    }

    @Override
    public kt5 l() {
        kt5 kt5Var = this.q;
        if (kt5Var == null) {
            kt5 c = kt5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return kt5Var;
    }

    @Override
    public b8d m(int i, int i2, int i3, int i4) {
        return b8d.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(kt5 kt5Var) {
    }
}
