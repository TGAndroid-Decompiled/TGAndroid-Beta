package defpackage;

import android.os.Bundle;
public final class kh1 extends cw1 {
    public final ly0 Qd;

    public kh1(Bundle bundle, ly0 ly0Var) {
        super(bundle);
        this.Qd = ly0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ly0 ly0Var = this.Qd;
        ly0Var.U(null);
        ly0Var.show();
    }
}
