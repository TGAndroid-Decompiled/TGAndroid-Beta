package defpackage;

import android.view.Menu;
public final class d5c implements ec6, dc6 {
    public final o04 a;
    public final Menu b;

    public d5c(o04 o04Var, Menu menu) {
        this.a = o04Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        o04 o04Var = this.a;
        o04Var.b = str;
        o04Var.b(this.b);
    }

    @Override
    public final void j(Exception exc) {
        rk4.d("mlkit: failed to detect language in selection");
        rk4.g(exc, true);
        o04 o04Var = this.a;
        o04Var.b = null;
        o04Var.b(this.b);
    }
}
