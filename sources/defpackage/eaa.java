package defpackage;

import java.io.Closeable;
public final class eaa implements bf6, Closeable {
    public final String a;
    public final daa b;
    public boolean c;

    public eaa(String str, daa daaVar) {
        this.a = str;
        this.b = daaVar;
    }

    public final void a(pp ppVar, we6 we6Var) {
        ppVar.getClass();
        we6Var.getClass();
        if (!this.c) {
            this.c = true;
            we6Var.a(this);
            ppVar.f(this.a, this.b.e);
            return;
        }
        wzb.b("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(ef6 ef6Var, ue6 ue6Var) {
        if (ue6Var == ue6.ON_DESTROY) {
            this.c = false;
            ef6Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
