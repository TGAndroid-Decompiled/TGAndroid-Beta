package defpackage;

import java.io.Closeable;
public final class fy9 implements h66, Closeable {
    public final String a;
    public final ey9 b;
    public boolean c;

    public fy9(String str, ey9 ey9Var) {
        this.a = str;
        this.b = ey9Var;
    }

    public final void a(no noVar, c66 c66Var) {
        noVar.getClass();
        c66Var.getClass();
        if (!this.c) {
            this.c = true;
            c66Var.a(this);
            noVar.f(this.a, this.b.e);
            return;
        }
        nmb.g("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(k66 k66Var, a66 a66Var) {
        if (a66Var == a66.ON_DESTROY) {
            this.c = false;
            k66Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
