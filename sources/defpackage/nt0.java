package defpackage;

import android.os.Bundle;
public final class nt0 extends xl3 {
    public final p J4;
    public final pt0 K4;

    public nt0(pt0 pt0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.K4 = pt0Var;
        this.J4 = pVar;
    }

    @Override
    public final boolean d3() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        pt0 pt0Var = this.K4;
        if (!pt0Var.T1) {
            pt0Var.T1 = true;
            this.J4.a("USER_DECLINED", null);
        }
    }
}
