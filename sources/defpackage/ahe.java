package defpackage;

import android.view.Menu;
public final class ahe implements b66, a66 {
    public final kx3 a;
    public final Menu b;

    public ahe(kx3 kx3Var, Menu menu) {
        this.a = kx3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        kx3 kx3Var = this.a;
        kx3Var.b = str;
        kx3Var.b(this.b);
    }

    @Override
    public final void o(Exception exc) {
        tg4.d("mlkit: failed to detect language in selection");
        tg4.g(exc, true);
        kx3 kx3Var = this.a;
        kx3Var.b = null;
        kx3Var.b(this.b);
    }
}
