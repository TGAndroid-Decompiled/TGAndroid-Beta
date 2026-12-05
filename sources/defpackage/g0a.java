package defpackage;

import java.io.Closeable;
public final class g0a implements m76, Closeable {
    public final String a;
    public final f0a b;
    public boolean c;

    public g0a(String str, f0a f0aVar) {
        this.a = str;
        this.b = f0aVar;
    }

    public final void a(bp bpVar, h76 h76Var) {
        bpVar.getClass();
        h76Var.getClass();
        if (!this.c) {
            this.c = true;
            h76Var.a(this);
            bpVar.f(this.a, this.b.e);
            return;
        }
        xob.c("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(p76 p76Var, f76 f76Var) {
        if (f76Var == f76.ON_DESTROY) {
            this.c = false;
            p76Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
