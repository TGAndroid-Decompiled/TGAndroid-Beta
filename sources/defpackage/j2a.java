package defpackage;

import java.io.Closeable;
public final class j2a implements s96, Closeable {
    public final String a;
    public final i2a b;
    public boolean c;

    public j2a(String str, i2a i2aVar) {
        this.a = str;
        this.b = i2aVar;
    }

    public final void a(op opVar, n96 n96Var) {
        opVar.getClass();
        n96Var.getClass();
        if (!this.c) {
            this.c = true;
            n96Var.a(this);
            opVar.f(this.a, this.b.e);
            return;
        }
        irb.b("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(v96 v96Var, l96 l96Var) {
        if (l96Var == l96.ON_DESTROY) {
            this.c = false;
            v96Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
