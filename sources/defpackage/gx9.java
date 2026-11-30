package defpackage;

import java.io.Closeable;
public final class gx9 implements k56, Closeable {
    public final String a;
    public final fx9 b;
    public boolean c;

    public gx9(String str, fx9 fx9Var) {
        this.a = str;
        this.b = fx9Var;
    }

    public final void a(oo ooVar, f56 f56Var) {
        ooVar.getClass();
        f56Var.getClass();
        if (!this.c) {
            this.c = true;
            f56Var.a(this);
            ooVar.f(this.a, this.b.e);
            return;
        }
        llb.g("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(n56 n56Var, d56 d56Var) {
        if (d56Var == d56.ON_DESTROY) {
            this.c = false;
            n56Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
