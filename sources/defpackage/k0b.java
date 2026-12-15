package defpackage;

import android.content.Context;
public final class k0b extends wz0 {
    public fn3 O1;

    public k0b(Context context) {
        super(context, null, true, false, null);
        G();
        this.u1 = true;
        this.t1 = true;
        O0();
        ag9 ag9Var = this.j1;
        int i = this.s0;
        ag9Var.setPadding(i, 0, i, 0);
        this.j1.k(new wo7(this, (byte) 27));
        this.j1.setOnItemClickListener(new dc9(this, (byte) 11));
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        fn3 fn3Var = new fn3(ag9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = fn3Var;
        fn3Var.r = false;
        return fn3Var;
    }

    @Override
    public final CharSequence E0() {
        return fi6.M0(2131745461, null);
    }
}
