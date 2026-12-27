package defpackage;

import android.view.Menu;
public final class opd implements zb6, yb6 {
    public final l04 a;
    public final Menu b;

    public opd(l04 l04Var, Menu menu) {
        this.a = l04Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        l04 l04Var = this.a;
        l04Var.b = str;
        l04Var.b(this.b);
    }

    @Override
    public final void n(Exception exc) {
        mk4.d("mlkit: failed to detect language in selection");
        mk4.g(exc, true);
        l04 l04Var = this.a;
        l04Var.b = null;
        l04Var.b(this.b);
    }
}
