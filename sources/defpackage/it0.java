package defpackage;

import android.os.Bundle;
public final class it0 extends sl3 {
    public final p I4;
    public final kt0 J4;

    public it0(kt0 kt0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.J4 = kt0Var;
        this.I4 = pVar;
    }

    @Override
    public final boolean e3() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        kt0 kt0Var = this.J4;
        if (!kt0Var.T1) {
            kt0Var.T1 = true;
            this.I4.a("USER_DECLINED", null);
        }
    }
}
