package defpackage;

import android.content.Context;
public abstract class rk2 extends rsc {
    public qk2 x0;

    public rk2(Context context) {
        super(context);
        b(new pk2((n29) this, (byte) 0));
    }

    public void setAdapter(qk2 qk2Var) {
        this.x0 = qk2Var;
        super.setAdapter((k38) qk2Var);
        if (qk2Var != null) {
            x(qk2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(k38 k38Var) {
        if (k38Var instanceof qk2) {
            setAdapter((qk2) k38Var);
        } else {
            ld8.h();
        }
    }
}
