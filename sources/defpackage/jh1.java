package defpackage;

import android.os.Bundle;
public final class jh1 extends bw1 {
    public final ly0 Vd;

    public jh1(Bundle bundle, ly0 ly0Var) {
        super(bundle);
        this.Vd = ly0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        ly0 ly0Var = this.Vd;
        ly0Var.U(null);
        ly0Var.show();
    }
}
