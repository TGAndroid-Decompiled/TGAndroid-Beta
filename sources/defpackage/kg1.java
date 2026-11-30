package defpackage;

import android.os.Bundle;
public final class kg1 extends cv1 {
    public final nx0 Nd;

    public kg1(Bundle bundle, nx0 nx0Var) {
        super(bundle);
        this.Nd = nx0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nx0 nx0Var = this.Nd;
        nx0Var.Y(null);
        nx0Var.show();
    }
}
