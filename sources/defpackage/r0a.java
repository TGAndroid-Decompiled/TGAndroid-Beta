package defpackage;

import java.io.Closeable;
public final class r0a implements r76, Closeable {
    public final String a;
    public final q0a b;
    public boolean c;

    public r0a(String str, q0a q0aVar) {
        this.a = str;
        this.b = q0aVar;
    }

    public final void a(gp gpVar, m76 m76Var) {
        gpVar.getClass();
        m76Var.getClass();
        if (!this.c) {
            this.c = true;
            m76Var.a(this);
            gpVar.f(this.a, this.b.e);
            return;
        }
        fpb.c("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(u76 u76Var, k76 k76Var) {
        if (k76Var == k76.ON_DESTROY) {
            this.c = false;
            u76Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
