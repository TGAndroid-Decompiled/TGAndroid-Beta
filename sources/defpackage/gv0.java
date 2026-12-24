package defpackage;

import android.os.Bundle;
public final class gv0 extends gq3 {
    public final o M4;
    public final iv0 N4;

    public gv0(iv0 iv0Var, Bundle bundle, o oVar) {
        super(bundle);
        this.N4 = iv0Var;
        this.M4 = oVar;
    }

    @Override
    public final boolean l3() {
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        iv0 iv0Var = this.N4;
        if (!iv0Var.W1) {
            iv0Var.W1 = true;
            this.M4.a("USER_DECLINED", null);
        }
    }
}
