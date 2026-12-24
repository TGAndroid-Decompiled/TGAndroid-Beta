package defpackage;

import android.view.Menu;
public final class k6c implements hc6, gc6 {
    public final q04 a;
    public final Menu b;

    public k6c(q04 q04Var, Menu menu) {
        this.a = q04Var;
        this.b = menu;
    }

    @Override
    public final void a(String str) {
        q04 q04Var = this.a;
        q04Var.b = str;
        q04Var.b(this.b);
    }

    @Override
    public final void j(Exception exc) {
        tk4.d("mlkit: failed to detect language in selection");
        tk4.g(exc, true);
        q04 q04Var = this.a;
        q04Var.b = null;
        q04Var.b(this.b);
    }
}
