package defpackage;

import android.view.Menu;
public final class dwb implements r56, q56 {
    public final uw3 a;
    public final Menu b;

    public dwb(uw3 uw3Var, Menu menu) {
        this.a = uw3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        uw3 uw3Var = this.a;
        uw3Var.b = str;
        uw3Var.b(this.b);
    }

    @Override
    public final void k(Exception exc) {
        bg4.d("mlkit: failed to detect language in selection");
        bg4.g(exc, true);
        uw3 uw3Var = this.a;
        uw3Var.b = null;
        uw3Var.b(this.b);
    }
}
