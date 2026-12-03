package defpackage;

import android.view.View;
public final class un4 {
    public final fp4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public un4(fp4 fp4Var) {
        this.a = fp4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            fp4 fp4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = fp4Var.a;
                vl0 vl0Var = fp4Var.l;
                view.removeOnLayoutChangeListener(vl0Var);
                fp4Var.a.addOnLayoutChangeListener(vl0Var);
                fp4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            dp4 dp4Var = fp4Var.b;
            if (!dp4Var.e()) {
                return;
            }
            dp4Var.G = true;
            dp4Var.x.start();
            dp4Var.D.setEmpty();
        }
    }
}
