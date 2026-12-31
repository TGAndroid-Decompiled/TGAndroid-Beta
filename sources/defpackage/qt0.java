package defpackage;

import android.os.Bundle;
public final class qt0 extends jl3 {
    public final p M4;
    public final st0 N4;

    public qt0(st0 st0Var, Bundle bundle, p pVar) {
        super(bundle);
        this.N4 = st0Var;
        this.M4 = pVar;
    }

    @Override
    public final boolean l3() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        st0 st0Var = this.N4;
        if (!st0Var.W1) {
            st0Var.W1 = true;
            this.M4.a("USER_DECLINED", null);
        }
    }
}
