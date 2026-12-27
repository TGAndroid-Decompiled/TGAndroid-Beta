package defpackage;

import java.io.Closeable;
public final class kba implements cg6, Closeable {
    public final String a;
    public final jba b;
    public boolean c;

    public kba(String str, jba jbaVar) {
        this.a = str;
        this.b = jbaVar;
    }

    public final void a(nq nqVar, xf6 xf6Var) {
        nqVar.getClass();
        xf6Var.getClass();
        if (!this.c) {
            this.c = true;
            xf6Var.a(this);
            nqVar.f(this.a, this.b.e);
            return;
        }
        dld.b("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(fg6 fg6Var, vf6 vf6Var) {
        if (vf6Var == vf6.ON_DESTROY) {
            this.c = false;
            fg6Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
