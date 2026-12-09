package defpackage;

import android.view.Menu;
public final class nub implements w46, v46 {
    public final gw3 a;
    public final Menu b;

    public nub(gw3 gw3Var, Menu menu) {
        this.a = gw3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        gw3 gw3Var = this.a;
        gw3Var.b = str;
        gw3Var.b(this.b);
    }

    @Override
    public final void l(Exception exc) {
        mf4.d("mlkit: failed to detect language in selection");
        mf4.g(exc, true);
        gw3 gw3Var = this.a;
        gw3Var.b = null;
        gw3Var.b(this.b);
    }
}
