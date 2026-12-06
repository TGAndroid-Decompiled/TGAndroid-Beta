package defpackage;

import android.content.Context;
public abstract class bk2 extends cqc {
    public ak2 x0;

    public bk2(Context context) {
        super(context);
        b(new zj2((g09) this, (byte) 0));
    }

    public void setAdapter(ak2 ak2Var) {
        this.x0 = ak2Var;
        super.setAdapter((h18) ak2Var);
        if (ak2Var != null) {
            x(ak2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(h18 h18Var) {
        if (h18Var instanceof ak2) {
            setAdapter((ak2) h18Var);
        } else {
            hb8.i();
        }
    }
}
