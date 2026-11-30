package defpackage;

import android.view.View;
public final class cm4 {
    public final nn4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public cm4(nn4 nn4Var) {
        this.a = nn4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            nn4 nn4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = nn4Var.a;
                xk0 xk0Var = nn4Var.l;
                view.removeOnLayoutChangeListener(xk0Var);
                nn4Var.a.addOnLayoutChangeListener(xk0Var);
                nn4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            ln4 ln4Var = nn4Var.b;
            if (!ln4Var.e()) {
                return;
            }
            ln4Var.G = true;
            ln4Var.x.start();
            ln4Var.D.setEmpty();
        }
    }
}
