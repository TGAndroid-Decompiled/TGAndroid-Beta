package defpackage;

import android.view.View;
public final class sp4 {
    public final dr4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public sp4(dr4 dr4Var) {
        this.a = dr4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            dr4 dr4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = dr4Var.a;
                qq4 qq4Var = dr4Var.l;
                view.removeOnLayoutChangeListener(qq4Var);
                dr4Var.a.addOnLayoutChangeListener(qq4Var);
                dr4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            br4 br4Var = dr4Var.b;
            if (!br4Var.e()) {
                return;
            }
            br4Var.G = true;
            br4Var.x.start();
            br4Var.D.setEmpty();
        }
    }
}
