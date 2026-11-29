package defpackage;

import android.os.Bundle;
public final class ih1 extends zv1 {
    public final my0 Md;

    public ih1(Bundle bundle, my0 my0Var) {
        super(bundle);
        this.Md = my0Var;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        my0 my0Var = this.Md;
        my0Var.Y(null);
        my0Var.show();
    }
}
