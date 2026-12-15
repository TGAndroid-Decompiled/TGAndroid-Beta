package defpackage;

import android.content.Context;
public abstract class rk2 extends nsc {
    public qk2 x0;

    public rk2(Context context) {
        super(context);
        b(new pk2((k29) this, (byte) 0));
    }

    public void setAdapter(qk2 qk2Var) {
        this.x0 = qk2Var;
        super.setAdapter((g38) qk2Var);
        if (qk2Var != null) {
            x(qk2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(g38 g38Var) {
        if (g38Var instanceof qk2) {
            setAdapter((qk2) g38Var);
        } else {
            id8.h();
        }
    }
}
