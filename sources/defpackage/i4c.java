package defpackage;

import android.view.Menu;
public final class i4c implements za6, ya6 {
    public final iz3 a;
    public final Menu b;

    public i4c(iz3 iz3Var, Menu menu) {
        this.a = iz3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        iz3 iz3Var = this.a;
        iz3Var.b = str;
        iz3Var.b(this.b);
    }

    @Override
    public final void j(Exception exc) {
        pj4.d("mlkit: failed to detect language in selection");
        pj4.g(exc, true);
        iz3 iz3Var = this.a;
        iz3Var.b = null;
        iz3Var.b(this.b);
    }
}
