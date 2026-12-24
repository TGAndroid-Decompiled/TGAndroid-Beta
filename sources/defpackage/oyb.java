package defpackage;

import android.view.Menu;
public final class oyb implements g66, f66 {
    public final ww3 a;
    public final Menu b;

    public oyb(ww3 ww3Var, Menu menu) {
        this.a = ww3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        ww3 ww3Var = this.a;
        ww3Var.b = str;
        ww3Var.b(this.b);
    }

    @Override
    public final void l(Exception exc) {
        zf4.d("mlkit: failed to detect language in selection");
        zf4.g(exc, true);
        ww3 ww3Var = this.a;
        ww3Var.b = null;
        ww3Var.b(this.b);
    }
}
