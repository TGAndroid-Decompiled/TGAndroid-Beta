package defpackage;

import android.content.Context;
public abstract class fk2 extends wqc {
    public ek2 x0;

    public fk2(Context context) {
        super(context);
        b(new dk2((p19) this, (byte) 0));
    }

    public void setAdapter(ek2 ek2Var) {
        this.x0 = ek2Var;
        super.setAdapter((m28) ek2Var);
        if (ek2Var != null) {
            x(ek2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(m28 m28Var) {
        if (m28Var instanceof ek2) {
            setAdapter((ek2) m28Var);
        } else {
            mc8.i();
        }
    }
}
