package defpackage;

import android.os.Bundle;
public final class mj1 extends yx1 {
    public final i01 ie;

    public mj1(Bundle bundle, i01 i01Var) {
        super(bundle);
        this.ie = i01Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        i01 i01Var = this.ie;
        i01Var.U(null);
        i01Var.show();
    }
}
