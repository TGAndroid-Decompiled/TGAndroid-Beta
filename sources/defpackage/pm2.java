package defpackage;

import android.content.Context;
public abstract class pm2 extends poe {
    public om2 A0;

    public pm2(Context context) {
        super(context);
        b(new nm2((la9) this, (byte) 0));
    }

    public void setAdapter(om2 om2Var) {
        this.A0 = om2Var;
        super.setAdapter((ib8) om2Var);
        if (om2Var != null) {
            x(om2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(ib8 ib8Var) {
        if (ib8Var instanceof om2) {
            setAdapter((om2) ib8Var);
        } else {
            lf8.d();
        }
    }
}
