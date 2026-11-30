package defpackage;

import android.content.Context;
public final class ita extends oy0 {
    public wk3 S1;

    public ita(Context context) {
        super(context, null, true, false, null);
        J();
        this.y1 = true;
        this.x1 = true;
        U0();
        l99 l99Var = this.n1;
        int i = this.u0;
        l99Var.setPadding(i, 0, i, 0);
        this.n1.j(new cb8(this, (byte) 24));
        this.n1.setOnItemClickListener(new b69(this, (byte) 10));
    }

    @Override
    public final k99 H0(l99 l99Var) {
        wk3 wk3Var = new wk3(l99Var, getContext(), this.a, 0, true, this.J0);
        this.S1 = wk3Var;
        wk3Var.r = false;
        return wk3Var;
    }

    @Override
    public final CharSequence K0() {
        return sc6.M0(2131745541, null);
    }
}
