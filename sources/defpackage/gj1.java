package defpackage;

import android.os.Bundle;
public final class gj1 extends rx1 {
    public final d01 je;

    public gj1(Bundle bundle, d01 d01Var) {
        super(bundle);
        this.je = d01Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        d01 d01Var = this.je;
        d01Var.U(null);
        d01Var.show();
    }
}
