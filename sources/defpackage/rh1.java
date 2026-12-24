package defpackage;

import android.os.Bundle;
public final class rh1 extends zv1 {
    public final ry0 be;

    public rh1(Bundle bundle, ry0 ry0Var) {
        super(bundle);
        this.be = ry0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ry0 ry0Var = this.be;
        ry0Var.U(null);
        ry0Var.show();
    }
}
