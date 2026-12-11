package defpackage;

import android.content.Context;
public final class aza extends wz0 {
    public sm3 O1;

    public aza(Context context) {
        super(context, null, true, false, null);
        F();
        this.u1 = true;
        this.t1 = true;
        O0();
        ye9 ye9Var = this.j1;
        int i = this.s0;
        ye9Var.setPadding(i, 0, i, 0);
        this.j1.j(new ao7(this, (byte) 27));
        this.j1.setOnItemClickListener(new cb9(this, (byte) 11));
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        sm3 sm3Var = new sm3(ye9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = sm3Var;
        sm3Var.r = false;
        return sm3Var;
    }

    @Override
    public final CharSequence E0() {
        return jh6.M0(2131745477, null);
    }
}
