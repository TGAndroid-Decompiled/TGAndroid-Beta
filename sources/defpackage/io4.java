package defpackage;

import android.view.View;
public final class io4 {
    public final tp4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public io4(tp4 tp4Var) {
        this.a = tp4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            tp4 tp4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = tp4Var.a;
                gp4 gp4Var = tp4Var.l;
                view.removeOnLayoutChangeListener(gp4Var);
                tp4Var.a.addOnLayoutChangeListener(gp4Var);
                tp4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            rp4 rp4Var = tp4Var.b;
            if (!rp4Var.e()) {
                return;
            }
            rp4Var.G = true;
            rp4Var.x.start();
            rp4Var.D.setEmpty();
        }
    }
}
