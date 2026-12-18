package defpackage;

import android.view.View;
public final class rs4 {
    public final cu4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public rs4(cu4 cu4Var) {
        this.a = cu4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            cu4 cu4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = cu4Var.a;
                pt4 pt4Var = cu4Var.l;
                view.removeOnLayoutChangeListener(pt4Var);
                cu4Var.a.addOnLayoutChangeListener(pt4Var);
                cu4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            au4 au4Var = cu4Var.b;
            if (!au4Var.e()) {
                return;
            }
            au4Var.G = true;
            au4Var.x.start();
            au4Var.D.setEmpty();
        }
    }
}
