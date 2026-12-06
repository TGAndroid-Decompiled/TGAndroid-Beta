package defpackage;

import android.os.Bundle;
public final class ph1 extends gw1 {
    public final qy0 Vd;

    public ph1(Bundle bundle, qy0 qy0Var) {
        super(bundle);
        this.Vd = qy0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        qy0 qy0Var = this.Vd;
        qy0Var.U(null);
        qy0Var.show();
    }
}
