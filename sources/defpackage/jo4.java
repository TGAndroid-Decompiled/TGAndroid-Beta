package defpackage;

import android.view.View;
public final class jo4 {
    public final vp4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public jo4(vp4 vp4Var) {
        this.a = vp4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            vp4 vp4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = vp4Var.a;
                ip4 ip4Var = vp4Var.l;
                view.removeOnLayoutChangeListener(ip4Var);
                vp4Var.a.addOnLayoutChangeListener(ip4Var);
                vp4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            tp4 tp4Var = vp4Var.b;
            if (!tp4Var.e()) {
                return;
            }
            tp4Var.G = true;
            tp4Var.x.start();
            tp4Var.D.setEmpty();
        }
    }
}
