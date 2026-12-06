package defpackage;

import android.view.Menu;
public final class rtb implements q36, p36 {
    public final cw3 a;
    public final Menu b;

    public rtb(cw3 cw3Var, Menu menu) {
        this.a = cw3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        cw3 cw3Var = this.a;
        cw3Var.b = str;
        cw3Var.b(this.b);
    }

    @Override
    public final void n(Exception exc) {
        if4.d("mlkit: failed to detect language in selection");
        if4.g(exc, true);
        cw3 cw3Var = this.a;
        cw3Var.b = null;
        cw3Var.b(this.b);
    }
}
