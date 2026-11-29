package defpackage;

import android.os.Bundle;
public final class kt0 extends bl3 {
    public final p I4;
    public final mt0 J4;

    public kt0(mt0 mt0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.J4 = mt0Var;
        this.I4 = pVar;
    }

    @Override
    public final boolean e3() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        mt0 mt0Var = this.J4;
        if (!mt0Var.X1) {
            mt0Var.X1 = true;
            this.I4.a("USER_DECLINED", null);
        }
    }
}
