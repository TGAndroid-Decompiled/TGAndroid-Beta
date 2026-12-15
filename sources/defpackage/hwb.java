package defpackage;

import android.view.Menu;
public final class hwb implements u56, t56 {
    public final vw3 a;
    public final Menu b;

    public hwb(vw3 vw3Var, Menu menu) {
        this.a = vw3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        vw3 vw3Var = this.a;
        vw3Var.b = str;
        vw3Var.b(this.b);
    }

    @Override
    public final void k(Exception exc) {
        cg4.d("mlkit: failed to detect language in selection");
        cg4.g(exc, true);
        vw3 vw3Var = this.a;
        vw3Var.b = null;
        vw3Var.b(this.b);
    }
}
