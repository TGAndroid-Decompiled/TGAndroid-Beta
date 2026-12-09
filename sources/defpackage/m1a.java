package defpackage;

import java.io.Closeable;
public final class m1a implements y86, Closeable {
    public final String a;
    public final l1a b;
    public boolean c;

    public m1a(String str, l1a l1aVar) {
        this.a = str;
        this.b = l1aVar;
    }

    public final void a(np npVar, t86 t86Var) {
        npVar.getClass();
        t86Var.getClass();
        if (!this.c) {
            this.c = true;
            t86Var.a(this);
            npVar.f(this.a, this.b.e);
            return;
        }
        bqb.d("Already attached to lifecycleOwner");
    }

    @Override
    public final void b(b96 b96Var, r86 r86Var) {
        if (r86Var == r86.ON_DESTROY) {
            this.c = false;
            b96Var.m().b(this);
        }
    }

    @Override
    public final void close() {
    }
}
