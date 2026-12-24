package defpackage;

import android.os.Bundle;
public final class ot0 extends om3 {
    public final p J4;
    public final qt0 K4;

    public ot0(qt0 qt0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.K4 = qt0Var;
        this.J4 = pVar;
    }

    @Override
    public final boolean e3() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        qt0 qt0Var = this.K4;
        if (!qt0Var.T1) {
            qt0Var.T1 = true;
            this.J4.a("USER_DECLINED", null);
        }
    }
}
