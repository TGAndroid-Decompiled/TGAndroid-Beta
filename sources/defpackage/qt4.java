package defpackage;

import android.view.View;
public final class qt4 {
    public final bv4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public qt4(bv4 bv4Var) {
        this.a = bv4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            bv4 bv4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = bv4Var.a;
                ou4 ou4Var = bv4Var.l;
                view.removeOnLayoutChangeListener(ou4Var);
                bv4Var.a.addOnLayoutChangeListener(ou4Var);
                bv4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            zu4 zu4Var = bv4Var.b;
            if (!zu4Var.e()) {
                return;
            }
            zu4Var.G = true;
            zu4Var.x.start();
            zu4Var.D.setEmpty();
        }
    }
}
