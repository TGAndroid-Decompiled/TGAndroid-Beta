package defpackage;

import android.view.Menu;
public final class apb implements b16, a16 {
    public final dv3 a;
    public final Menu b;

    public apb(dv3 dv3Var, Menu menu) {
        this.a = dv3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        dv3 dv3Var = this.a;
        dv3Var.b = str;
        dv3Var.b(this.b);
    }

    @Override
    public final void n(Exception exc) {
        fd4.d("mlkit: failed to detect language in selection");
        fd4.g(exc, true);
        dv3 dv3Var = this.a;
        dv3Var.b = null;
        dv3Var.b(this.b);
    }
}
