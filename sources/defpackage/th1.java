package defpackage;

import android.os.Bundle;
public final class th1 extends kw1 {
    public final vy0 Vd;

    public th1(Bundle bundle, vy0 vy0Var) {
        super(bundle);
        this.Vd = vy0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        vy0 vy0Var = this.Vd;
        vy0Var.U(null);
        vy0Var.show();
    }
}
