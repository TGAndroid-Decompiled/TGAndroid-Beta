package defpackage;

import android.view.View;
public final class eo4 {
    public final pp4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public eo4(pp4 pp4Var) {
        this.a = pp4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            pp4 pp4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = pp4Var.a;
                cp4 cp4Var = pp4Var.l;
                view.removeOnLayoutChangeListener(cp4Var);
                pp4Var.a.addOnLayoutChangeListener(cp4Var);
                pp4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            np4 np4Var = pp4Var.b;
            if (!np4Var.e()) {
                return;
            }
            np4Var.G = true;
            np4Var.x.start();
            np4Var.D.setEmpty();
        }
    }
}
