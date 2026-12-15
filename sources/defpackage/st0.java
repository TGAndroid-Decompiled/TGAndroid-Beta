package defpackage;

import android.os.Bundle;
public final class st0 extends nm3 {
    public final p J4;
    public final ut0 K4;

    public st0(ut0 ut0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.K4 = ut0Var;
        this.J4 = pVar;
    }

    @Override
    public final boolean e3() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ut0 ut0Var = this.K4;
        if (!ut0Var.T1) {
            ut0Var.T1 = true;
            this.J4.a("USER_DECLINED", null);
        }
    }
}
