package defpackage;

import android.content.Context;
public final class n0b extends wz0 {
    public fn3 O1;

    public n0b(Context context) {
        super(context, null, true, false, null);
        G();
        this.u1 = true;
        this.t1 = true;
        O0();
        dg9 dg9Var = this.j1;
        int i = this.s0;
        dg9Var.setPadding(i, 0, i, 0);
        this.j1.k(new zo7(this, (byte) 27));
        this.j1.setOnItemClickListener(new gc9(this, (byte) 11));
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        fn3 fn3Var = new fn3(dg9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = fn3Var;
        fn3Var.r = false;
        return fn3Var;
    }

    @Override
    public final CharSequence E0() {
        return hi6.M0(2131745461, null);
    }
}
