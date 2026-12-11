package defpackage;

import android.os.Bundle;
public final class rh1 extends hw1 {
    public final vy0 Zd;

    public rh1(Bundle bundle, vy0 vy0Var) {
        super(bundle);
        this.Zd = vy0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        vy0 vy0Var = this.Zd;
        vy0Var.U(null);
        vy0Var.show();
    }
}
