package defpackage;

import android.content.Context;
public abstract class fk2 extends mqc {
    public ek2 x0;

    public fk2(Context context) {
        super(context);
        b(new dk2((e19) this, (byte) 0));
    }

    public void setAdapter(ek2 ek2Var) {
        this.x0 = ek2Var;
        super.setAdapter((b28) ek2Var);
        if (ek2Var != null) {
            x(ek2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(b28 b28Var) {
        if (b28Var instanceof ek2) {
            setAdapter((ek2) b28Var);
        } else {
            dc8.i();
        }
    }
}
