package defpackage;

import android.content.Context;
public abstract class vm2 extends y3d {
    public um2 A0;

    public vm2(Context context) {
        super(context);
        b(new tm2((q99) this, (byte) 0));
    }

    public void setAdapter(um2 um2Var) {
        this.A0 = um2Var;
        super.setAdapter((na8) um2Var);
        if (um2Var != null) {
            x(um2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(na8 na8Var) {
        if (na8Var instanceof um2) {
            setAdapter((um2) na8Var);
        } else {
            qe8.d();
        }
    }
}
