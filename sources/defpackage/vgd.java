package defpackage;

import android.view.WindowInsets;
public class vgd extends ugd {
    public hx5 o;
    public hx5 p;
    public hx5 q;

    public vgd(bhd bhdVar, WindowInsets windowInsets) {
        super(bhdVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public hx5 h() {
        hx5 hx5Var = this.p;
        if (hx5Var == null) {
            hx5 c = hx5.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return hx5Var;
    }

    @Override
    public hx5 j() {
        hx5 hx5Var = this.o;
        if (hx5Var == null) {
            hx5 c = hx5.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return hx5Var;
    }

    @Override
    public hx5 l() {
        hx5 hx5Var = this.q;
        if (hx5Var == null) {
            hx5 c = hx5.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return hx5Var;
    }

    @Override
    public bhd m(int i, int i2, int i3, int i4) {
        return bhd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(hx5 hx5Var) {
    }
}
