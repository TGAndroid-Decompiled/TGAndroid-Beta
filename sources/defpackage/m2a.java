package defpackage;

import java.io.Closeable;
public final class m2a implements u96, Closeable {
    public final String a;
    public final l2a b;
    public boolean c;

    public m2a(String str, l2a l2aVar) {
        this.a = str;
        this.b = l2aVar;
    }

    public final void a(op opVar, p96 p96Var) {
        opVar.getClass();
        p96Var.getClass();
        if (!this.c) {
            this.c = true;
            p96Var.a(this);
            opVar.f(this.a, this.b.e);
            return;
        }
        prb.b("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(x96 x96Var, n96 n96Var) {
        if (n96Var == n96.ON_DESTROY) {
            this.c = false;
            x96Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
