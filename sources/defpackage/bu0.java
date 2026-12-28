package defpackage;

import android.os.Bundle;
public final class bu0 extends zm3 {
    public final p M4;
    public final du0 N4;

    public bu0(du0 du0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.N4 = du0Var;
        this.M4 = pVar;
    }

    @Override
    public final boolean l3() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        du0 du0Var = this.N4;
        if (!du0Var.W1) {
            du0Var.W1 = true;
            this.M4.a("USER_DECLINED", null);
        }
    }
}
