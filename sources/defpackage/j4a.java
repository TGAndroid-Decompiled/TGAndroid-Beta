package defpackage;

import java.io.Closeable;
public final class j4a implements ja6, Closeable {
    public final String a;
    public final i4a b;
    public boolean c;

    public j4a(String str, i4a i4aVar) {
        this.a = str;
        this.b = i4aVar;
    }

    public final void a(op opVar, ea6 ea6Var) {
        opVar.getClass();
        ea6Var.getClass();
        if (!this.c) {
            this.c = true;
            ea6Var.a(this);
            opVar.f(this.a, this.b.e);
            return;
        }
        cub.b("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(ma6 ma6Var, ca6 ca6Var) {
        if (ca6Var == ca6.ON_DESTROY) {
            this.c = false;
            ma6Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
