package defpackage;

import android.content.Context;
public abstract class jj2 extends enc {
    public ij2 x0;

    public jj2(Context context) {
        super(context);
        b(new hj2((tx8) this, (byte) 0));
    }

    public void setAdapter(ij2 ij2Var) {
        this.x0 = ij2Var;
        super.setAdapter((zy7) ij2Var);
        if (ij2Var != null) {
            x(ij2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(zy7 zy7Var) {
        if (zy7Var instanceof ij2) {
            setAdapter((ij2) zy7Var);
        } else {
            we8.d();
        }
    }
}
