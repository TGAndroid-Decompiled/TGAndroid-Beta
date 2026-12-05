package defpackage;

import android.view.Menu;
public final class ktb implements l36, k36 {
    public final yv3 a;
    public final Menu b;

    public ktb(yv3 yv3Var, Menu menu) {
        this.a = yv3Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        yv3 yv3Var = this.a;
        yv3Var.b = str;
        yv3Var.b(this.b);
    }

    @Override
    public final void l(Exception exc) {
        ef4.d("mlkit: failed to detect language in selection");
        ef4.g(exc, true);
        yv3 yv3Var = this.a;
        yv3Var.b = null;
        yv3Var.b(this.b);
    }
}
