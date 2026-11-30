package defpackage;

import android.view.Menu;
public final class oob implements g06, f06 {
    public final eu3 a;
    public final Menu b;

    public oob(eu3 eu3Var, Menu menu) {
        this.a = eu3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        eu3 eu3Var = this.a;
        eu3Var.b = str;
        eu3Var.b(this.b);
    }

    @Override
    public final void l(Exception exc) {
        yc4.d("mlkit: failed to detect language in selection");
        yc4.g(exc, true);
        eu3 eu3Var = this.a;
        eu3Var.b = null;
        eu3Var.b(this.b);
    }
}
