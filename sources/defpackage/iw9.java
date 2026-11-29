package defpackage;

import java.io.Closeable;
public final class iw9 implements c56, Closeable {
    public final String a;
    public final hw9 b;
    public boolean c;

    public iw9(String str, hw9 hw9Var) {
        this.a = str;
        this.b = hw9Var;
    }

    public final void a(op opVar, x46 x46Var) {
        opVar.getClass();
        x46Var.getClass();
        if (!this.c) {
            this.c = true;
            x46Var.a(this);
            opVar.f(this.a, this.b.e);
            return;
        }
        okb.g("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(f56 f56Var, v46 v46Var) {
        if (v46Var == v46.ON_DESTROY) {
            this.c = false;
            f56Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
