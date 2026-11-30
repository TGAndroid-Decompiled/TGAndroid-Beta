package defpackage;

import android.os.Bundle;
public final class kg1 extends cv1 {
    public final nx0 Kd;

    public kg1(Bundle bundle, nx0 nx0Var) {
        super(bundle);
        this.Kd = nx0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        nx0 nx0Var = this.Kd;
        nx0Var.X(null);
        nx0Var.show();
    }
}
