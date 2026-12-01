package defpackage;

import android.content.Context;
public abstract class jj2 extends lnc {
    public ij2 x0;

    public jj2(Context context) {
        super(context);
        b(new hj2((xx8) this, (byte) 0));
    }

    public void setAdapter(ij2 ij2Var) {
        this.x0 = ij2Var;
        super.setAdapter((dz7) ij2Var);
        if (ij2Var != null) {
            x(ij2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(dz7 dz7Var) {
        if (dz7Var instanceof ij2) {
            setAdapter((ij2) dz7Var);
        } else {
            af8.d();
        }
    }
}
