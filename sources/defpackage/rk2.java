package defpackage;

import android.content.Context;
public abstract class rk2 extends yvc {
    public qk2 x0;

    public rk2(Context context) {
        super(context);
        b(new pk2((y39) this, (byte) 0));
    }

    public void setAdapter(qk2 qk2Var) {
        this.x0 = qk2Var;
        super.setAdapter((y48) qk2Var);
        if (qk2Var != null) {
            x(qk2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(y48 y48Var) {
        if (y48Var instanceof qk2) {
            setAdapter((qk2) y48Var);
        } else {
            ze8.h();
        }
    }
}
