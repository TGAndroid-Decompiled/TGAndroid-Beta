package defpackage;

import android.view.View;
public final class sn4 {
    public final dp4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public sn4(dp4 dp4Var) {
        this.a = dp4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            dp4 dp4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = dp4Var.a;
                ul0 ul0Var = dp4Var.l;
                view.removeOnLayoutChangeListener(ul0Var);
                dp4Var.a.addOnLayoutChangeListener(ul0Var);
                dp4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            bp4 bp4Var = dp4Var.b;
            if (!bp4Var.e()) {
                return;
            }
            bp4Var.G = true;
            bp4Var.x.start();
            bp4Var.D.setEmpty();
        }
    }
}
