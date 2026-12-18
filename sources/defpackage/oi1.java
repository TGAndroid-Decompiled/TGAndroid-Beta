package defpackage;

import android.os.Bundle;
public final class oi1 extends zw1 {
    public final jz0 ce;

    public oi1(Bundle bundle, jz0 jz0Var) {
        super(bundle);
        this.ce = jz0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jz0 jz0Var = this.ce;
        jz0Var.T(null);
        jz0Var.show();
    }
}
