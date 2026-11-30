package defpackage;

import android.content.Context;
public abstract class qi2 extends emc {
    public pi2 x0;

    public qi2(Context context) {
        super(context);
        b(new oi2((tw8) this, (byte) 0));
    }

    public void setAdapter(pi2 pi2Var) {
        this.x0 = pi2Var;
        super.setAdapter((yx7) pi2Var);
        if (pi2Var != null) {
            x(pi2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(yx7 yx7Var) {
        if (yx7Var instanceof pi2) {
            setAdapter((pi2) yx7Var);
        } else {
            vd8.d();
        }
    }
}
