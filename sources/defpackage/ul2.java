package defpackage;

import android.content.Context;
public abstract class ul2 extends z2d {
    public tl2 A0;

    public ul2(Context context) {
        super(context);
        b(new sl2((f99) this, (byte) 0));
    }

    public void setAdapter(tl2 tl2Var) {
        this.A0 = tl2Var;
        super.setAdapter((x98) tl2Var);
        if (tl2Var != null) {
            x(tl2Var.j(), false);
        }
    }

    @Override
    @Deprecated
    public void setAdapter(x98 x98Var) {
        if (x98Var instanceof tl2) {
            setAdapter((tl2) x98Var);
        } else {
            ce8.d();
        }
    }
}
