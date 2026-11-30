package defpackage;

import android.content.Context;
public abstract class pi2 extends wkc {
    public oi2 x0;

    public pi2(Context context) {
        super(context);
        b(new ni2((kv8) this, (byte) 0));
    }

    public void setAdapter(oi2 oi2Var) {
        this.x0 = oi2Var;
        super.setAdapter((rw7) oi2Var);
        if (oi2Var != null) {
            x(oi2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(rw7 rw7Var) {
        if (rw7Var instanceof oi2) {
            setAdapter((oi2) rw7Var);
        } else {
            q09.c();
        }
    }
}
