package defpackage;

import java.io.Closeable;
public final class p2a implements x96, Closeable {
    public final String a;
    public final o2a b;
    public boolean c;

    public p2a(String str, o2a o2aVar) {
        this.a = str;
        this.b = o2aVar;
    }

    public final void a(op opVar, s96 s96Var) {
        opVar.getClass();
        s96Var.getClass();
        if (!this.c) {
            this.c = true;
            s96Var.a(this);
            opVar.f(this.a, this.b.e);
            return;
        }
        vrb.b("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(aa6 aa6Var, q96 q96Var) {
        if (q96Var == q96.ON_DESTROY) {
            this.c = false;
            aa6Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
