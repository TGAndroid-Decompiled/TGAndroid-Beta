package defpackage;

import android.content.Context;
public final class nwa extends lz0 {
    public jm3 O1;

    public nwa(Context context) {
        super(context, null, true, false, null);
        F();
        this.u1 = true;
        this.t1 = true;
        O0();
        lc9 lc9Var = this.j1;
        int i = this.s0;
        lc9Var.setPadding(i, 0, i, 0);
        this.j1.j(new lu7(this, (byte) 25));
        this.j1.setOnItemClickListener(new c99(this, (byte) 10));
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        jm3 jm3Var = new jm3(lc9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = jm3Var;
        jm3Var.r = false;
        return jm3Var;
    }

    @Override
    public final CharSequence E0() {
        return of6.M0(2131745536, null);
    }
}
