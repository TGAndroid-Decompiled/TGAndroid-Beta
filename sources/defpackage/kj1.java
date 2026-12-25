package defpackage;

import android.os.Bundle;
public final class kj1 extends wx1 {
    public final h01 ie;

    public kj1(Bundle bundle, h01 h01Var) {
        super(bundle);
        this.ie = h01Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        h01 h01Var = this.ie;
        h01Var.U(null);
        h01Var.show();
    }
}
