package defpackage;

import android.os.Bundle;
public final class vs0 extends yk3 {
    public final p I4;
    public final xs0 J4;

    public vs0(xs0 xs0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.J4 = xs0Var;
        this.I4 = pVar;
    }

    @Override
    public final boolean e3() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        xs0 xs0Var = this.J4;
        if (!xs0Var.T1) {
            xs0Var.T1 = true;
            this.I4.a("USER_DECLINED", null);
        }
    }
}
