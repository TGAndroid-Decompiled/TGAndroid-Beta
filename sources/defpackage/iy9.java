package defpackage;

import java.io.Closeable;
public final class iy9 implements i66, Closeable {
    public final String a;
    public final hy9 b;
    public boolean c;

    public iy9(String str, hy9 hy9Var) {
        this.a = str;
        this.b = hy9Var;
    }

    public final void a(no noVar, d66 d66Var) {
        noVar.getClass();
        d66Var.getClass();
        if (!this.c) {
            this.c = true;
            d66Var.a(this);
            noVar.f(this.a, this.b.e);
            return;
        }
        qmb.g("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(l66 l66Var, b66 b66Var) {
        if (b66Var == b66.ON_DESTROY) {
            this.c = false;
            l66Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
