package defpackage;

import android.content.Context;
public abstract class qi2 extends erf {
    public pi2 A0;

    public qi2(Context context) {
        super(context);
        b(new oi2((ey8) this, (byte) 0));
    }

    public void setAdapter(pi2 pi2Var) {
        this.A0 = pi2Var;
        super.setAdapter((y08) pi2Var);
        if (pi2Var != null) {
            x(pi2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(y08 y08Var) {
        if (y08Var instanceof pi2) {
            setAdapter((pi2) y08Var);
        } else {
            h58.d();
        }
    }
}
