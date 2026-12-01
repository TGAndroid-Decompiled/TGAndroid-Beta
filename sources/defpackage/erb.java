package defpackage;

import android.view.Menu;
public final class erb implements g26, f26 {
    public final cv3 a;
    public final Menu b;

    public erb(cv3 cv3Var, Menu menu) {
        this.a = cv3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        cv3 cv3Var = this.a;
        cv3Var.b = str;
        cv3Var.b(this.b);
    }

    @Override
    public final void l(Exception exc) {
        zd4.d("mlkit: failed to detect language in selection");
        zd4.g(exc, true);
        cv3 cv3Var = this.a;
        cv3Var.b = null;
        cv3Var.b(this.b);
    }
}
