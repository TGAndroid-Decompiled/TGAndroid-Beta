package defpackage;

import android.content.Context;
public abstract class bk2 extends dff {
    public ak2 A0;

    public bk2(Context context) {
        super(context);
        b(new zj2((s19) this, (byte) 0));
    }

    public void setAdapter(ak2 ak2Var) {
        this.A0 = ak2Var;
        super.setAdapter((p38) ak2Var);
        if (ak2Var != null) {
            x(ak2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(p38 p38Var) {
        if (p38Var instanceof ak2) {
            setAdapter((ak2) p38Var);
        } else {
            q78.d();
        }
    }
}
