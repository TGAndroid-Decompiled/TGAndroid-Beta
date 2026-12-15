package defpackage;

import android.os.Bundle;
public final class uh1 extends gw1 {
    public final vy0 Yd;

    public uh1(Bundle bundle, vy0 vy0Var) {
        super(bundle);
        this.Yd = vy0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        vy0 vy0Var = this.Yd;
        vy0Var.U(null);
        vy0Var.show();
    }
}
