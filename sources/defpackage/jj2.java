package defpackage;

import android.content.Context;
public abstract class jj2 extends hnc {
    public ij2 x0;

    public jj2(Context context) {
        super(context);
        b(new hj2((wx8) this, (byte) 0));
    }

    public void setAdapter(ij2 ij2Var) {
        this.x0 = ij2Var;
        super.setAdapter((cz7) ij2Var);
        if (ij2Var != null) {
            x(ij2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(cz7 cz7Var) {
        if (cz7Var instanceof ij2) {
            setAdapter((ij2) cz7Var);
        } else {
            ze8.d();
        }
    }
}
