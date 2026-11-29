package defpackage;

import android.view.View;
public final class fm4 {
    public final on4 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e = true;
    public boolean f;
    public long g;

    public fm4(on4 on4Var) {
        this.a = on4Var;
    }

    public final void a() {
        if (this.f) {
            boolean z = this.b;
            on4 on4Var = this.a;
            if (!z && !this.c && !this.d && this.e) {
                View view = on4Var.a;
                xl0 xl0Var = on4Var.l;
                view.removeOnLayoutChangeListener(xl0Var);
                on4Var.a.addOnLayoutChangeListener(xl0Var);
                on4Var.c();
                this.g = System.currentTimeMillis();
                return;
            }
            mn4 mn4Var = on4Var.b;
            if (!mn4Var.e()) {
                return;
            }
            mn4Var.G = true;
            mn4Var.x.start();
            mn4Var.D.setEmpty();
        }
    }
}
