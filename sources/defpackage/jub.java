package defpackage;

import android.view.Menu;
public final class jub implements t46, s46 {
    public final ew3 a;
    public final Menu b;

    public jub(ew3 ew3Var, Menu menu) {
        this.a = ew3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        ew3 ew3Var = this.a;
        ew3Var.b = str;
        ew3Var.b(this.b);
    }

    @Override
    public final void r(Exception exc) {
        lf4.d("mlkit: failed to detect language in selection");
        lf4.g(exc, true);
        ew3 ew3Var = this.a;
        ew3Var.b = null;
        ew3Var.b(this.b);
    }
}
