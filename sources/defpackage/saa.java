package defpackage;

import java.io.Closeable;
public final class saa implements hg6, Closeable {
    public final String a;
    public final raa b;
    public boolean c;

    public saa(String str, raa raaVar) {
        this.a = str;
        this.b = raaVar;
    }

    public final void a(pq pqVar, cg6 cg6Var) {
        pqVar.getClass();
        cg6Var.getClass();
        if (!this.c) {
            this.c = true;
            cg6Var.a(this);
            pqVar.f(this.a, this.b.e);
            return;
        }
        qac.g("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(kg6 kg6Var, ag6 ag6Var) {
        if (ag6Var == ag6.ON_DESTROY) {
            this.c = false;
            kg6Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
