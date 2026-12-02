package defpackage;

import android.os.Bundle;
public final class jh1 extends bw1 {
    public final ky0 Nd;

    public jh1(Bundle bundle, ky0 ky0Var) {
        super(bundle);
        this.Nd = ky0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ky0 ky0Var = this.Nd;
        ky0Var.U(null);
        ky0Var.show();
    }
}
