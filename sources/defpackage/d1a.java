package defpackage;

import java.io.Closeable;
public final class d1a implements w86, Closeable {
    public final String a;
    public final c1a b;
    public boolean c;

    public d1a(String str, c1a c1aVar) {
        this.a = str;
        this.b = c1aVar;
    }

    public final void a(np npVar, r86 r86Var) {
        npVar.getClass();
        r86Var.getClass();
        if (!this.c) {
            this.c = true;
            r86Var.a(this);
            npVar.f(this.a, this.b.e);
            return;
        }
        xpb.d("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(z86 z86Var, p86 p86Var) {
        if (p86Var == p86.ON_DESTROY) {
            this.c = false;
            z86Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
