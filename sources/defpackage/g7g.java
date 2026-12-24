package defpackage;
public abstract class g7g implements Cloneable {
    public final h7g a;
    public h7g b;

    public g7g(h7g h7gVar) {
        this.a = h7gVar;
        if (!h7gVar.g()) {
            this.b = (h7g) h7gVar.h(4, null);
        } else {
            wo6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.h7g a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g7g.a():h7g");
    }

    public final h7g b() {
        boolean g = this.b.g();
        h7g h7gVar = this.b;
        if (!g) {
            return h7gVar;
        }
        h7gVar.getClass();
        c9g.c.a(h7gVar.getClass()).a(h7gVar);
        h7gVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            h7g h7gVar = (h7g) this.a.h(4, null);
            c9g.c.a(h7gVar.getClass()).c(h7gVar, this.b);
            this.b = h7gVar;
        }
    }

    public final Object clone() {
        g7g g7gVar = (g7g) this.a.h(5, null);
        g7gVar.b = b();
        return g7gVar;
    }
}
