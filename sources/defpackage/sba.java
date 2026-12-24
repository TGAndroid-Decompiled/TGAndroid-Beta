package defpackage;

import java.io.Closeable;
public final class sba implements kg6, Closeable {
    public final String a;
    public final rba b;
    public boolean c;

    public sba(String str, rba rbaVar) {
        this.a = str;
        this.b = rbaVar;
    }

    public final void a(pq pqVar, fg6 fg6Var) {
        pqVar.getClass();
        fg6Var.getClass();
        if (!this.c) {
            this.c = true;
            fg6Var.a(this);
            pqVar.f(this.a, this.b.e);
            return;
        }
        w5c.h("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(ng6 ng6Var, dg6 dg6Var) {
        if (dg6Var == dg6.ON_DESTROY) {
            this.c = false;
            ng6Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
