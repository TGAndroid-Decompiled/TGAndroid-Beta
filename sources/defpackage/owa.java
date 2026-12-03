package defpackage;

import android.content.Context;
public final class owa extends mz0 {
    public km3 O1;

    public owa(Context context) {
        super(context, null, true, false, null);
        F();
        this.u1 = true;
        this.t1 = true;
        O0();
        mc9 mc9Var = this.j1;
        int i = this.s0;
        mc9Var.setPadding(i, 0, i, 0);
        this.j1.j(new mu7(this, (byte) 25));
        this.j1.setOnItemClickListener(new d99(this, (byte) 10));
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        km3 km3Var = new km3(mc9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = km3Var;
        km3Var.r = false;
        return km3Var;
    }

    @Override
    public final CharSequence E0() {
        return qf6.M0(2131745533, null);
    }
}
