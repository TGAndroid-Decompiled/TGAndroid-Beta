package defpackage;

import android.os.Bundle;
public final class gu0 extends bp3 {
    public final o M4;
    public final iu0 N4;

    public gu0(iu0 iu0Var, Bundle bundle, o oVar) {
        super(bundle);
        this.N4 = iu0Var;
        this.M4 = oVar;
    }

    @Override
    public final boolean l3() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        iu0 iu0Var = this.N4;
        if (!iu0Var.W1) {
            iu0Var.W1 = true;
            this.M4.a("USER_DECLINED", null);
        }
    }
}
