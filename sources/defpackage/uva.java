package defpackage;

import android.content.Context;
public final class uva extends zy0 {
    public ql3 O1;

    public uva(Context context) {
        super(context, null, true, false, null);
        G();
        this.u1 = true;
        this.t1 = true;
        O0();
        tb9 tb9Var = this.j1;
        int i = this.s0;
        tb9Var.setPadding(i, 0, i, 0);
        this.j1.j(new vt7(this, (byte) 25));
        this.j1.setOnItemClickListener(new k89(this, (byte) 10));
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        ql3 ql3Var = new ql3(tb9Var, getContext(), this.a, 0, true, this.H0);
        this.O1 = ql3Var;
        ql3Var.r = false;
        return ql3Var;
    }

    @Override
    public final CharSequence E0() {
        return ve6.M0(2131745541, null);
    }
}
