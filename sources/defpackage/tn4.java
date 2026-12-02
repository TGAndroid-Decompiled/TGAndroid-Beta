package defpackage;

import android.view.View;
public final class tn4 {
    public final ep4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public tn4(ep4 ep4Var) {
        this.a = ep4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            ep4 ep4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = ep4Var.a;
                ul0 ul0Var = ep4Var.l;
                view.removeOnLayoutChangeListener(ul0Var);
                ep4Var.a.addOnLayoutChangeListener(ul0Var);
                ep4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            cp4 cp4Var = ep4Var.b;
            if (!cp4Var.e()) {
                return;
            }
            cp4Var.G = true;
            cp4Var.x.start();
            cp4Var.D.setEmpty();
        }
    }
}
