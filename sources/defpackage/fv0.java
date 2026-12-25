package defpackage;

import android.os.Bundle;
public final class fv0 extends eq3 {
    public final o M4;
    public final hv0 N4;

    public fv0(hv0 hv0Var, Bundle bundle, o oVar) {
        super(bundle);
        this.N4 = hv0Var;
        this.M4 = oVar;
    }

    @Override
    public final boolean l3() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        hv0 hv0Var = this.N4;
        if (!hv0Var.W1) {
            hv0Var.W1 = true;
            this.M4.a("USER_DECLINED", null);
        }
    }
}
