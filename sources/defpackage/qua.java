package defpackage;

import android.content.Context;
public final class qua extends oy0 {
    public yk3 S1;

    public qua(Context context) {
        super(context, null, true, false, null);
        J();
        this.y1 = true;
        this.x1 = true;
        U0();
        ra9 ra9Var = this.n1;
        int i = this.u0;
        ra9Var.setPadding(i, 0, i, 0);
        this.n1.j(new jc8(this, (byte) 24));
        this.n1.setOnItemClickListener(new h79(this, (byte) 10));
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        yk3 yk3Var = new yk3(ra9Var, getContext(), this.a, 0, true, this.J0);
        this.S1 = yk3Var;
        yk3Var.r = false;
        return yk3Var;
    }

    @Override
    public final CharSequence K0() {
        return xd6.M0(2131745541, null);
    }
}
