package defpackage;

import android.view.WindowInsets;
public class cpd extends bpd {
    public x26 o;
    public x26 p;
    public x26 q;

    public cpd(ipd ipdVar, WindowInsets windowInsets) {
        super(ipdVar, windowInsets);
        this.o = null;
        this.p = null;
        this.q = null;
    }

    @Override
    public x26 h() {
        x26 x26Var = this.p;
        if (x26Var == null) {
            x26 c = x26.c(this.c.getMandatorySystemGestureInsets());
            this.p = c;
            return c;
        }
        return x26Var;
    }

    @Override
    public x26 j() {
        x26 x26Var = this.o;
        if (x26Var == null) {
            x26 c = x26.c(this.c.getSystemGestureInsets());
            this.o = c;
            return c;
        }
        return x26Var;
    }

    @Override
    public x26 l() {
        x26 x26Var = this.q;
        if (x26Var == null) {
            x26 c = x26.c(this.c.getTappableElementInsets());
            this.q = c;
            return c;
        }
        return x26Var;
    }

    @Override
    public ipd m(int i, int i2, int i3, int i4) {
        return ipd.h(null, this.c.inset(i, i2, i3, i4));
    }

    @Override
    public void s(x26 x26Var) {
    }
}
