package defpackage;

import android.os.Bundle;
public final class ht0 extends rl3 {
    public final p I4;
    public final jt0 J4;

    public ht0(jt0 jt0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.J4 = jt0Var;
        this.I4 = pVar;
    }

    @Override
    public final boolean e3() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        jt0 jt0Var = this.J4;
        if (!jt0Var.T1) {
            jt0Var.T1 = true;
            this.I4.a("USER_DECLINED", null);
        }
    }
}
