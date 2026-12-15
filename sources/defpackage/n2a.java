package defpackage;

import java.io.Closeable;
public final class n2a implements v96, Closeable {
    public final String a;
    public final m2a b;
    public boolean c;

    public n2a(String str, m2a m2aVar) {
        this.a = str;
        this.b = m2aVar;
    }

    public final void a(op opVar, q96 q96Var) {
        opVar.getClass();
        q96Var.getClass();
        if (!this.c) {
            this.c = true;
            q96Var.a(this);
            opVar.f(this.a, this.b.e);
            return;
        }
        trb.b("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(y96 y96Var, o96 o96Var) {
        if (o96Var == o96.ON_DESTROY) {
            this.c = false;
            y96Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
