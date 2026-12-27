package defpackage;

import android.os.Bundle;
public final class bv0 extends zp3 {
    public final o M4;
    public final dv0 N4;

    public bv0(dv0 dv0Var, Bundle bundle, o oVar) {
        super(bundle);
        this.N4 = dv0Var;
        this.M4 = oVar;
    }

    @Override
    public final boolean l3() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        dv0 dv0Var = this.N4;
        if (!dv0Var.W1) {
            dv0Var.W1 = true;
            this.M4.a("USER_DECLINED", null);
        }
    }
}
