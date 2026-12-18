package defpackage;
public abstract class u4g implements Cloneable {
    public final v4g a;
    public v4g b;

    public u4g(v4g v4gVar) {
        this.a = v4gVar;
        if (!v4gVar.g()) {
            this.b = (v4g) v4gVar.h(4, null);
        } else {
            nn6.k("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.v4g a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u4g.a():v4g");
    }

    public final v4g b() {
        boolean g = this.b.g();
        v4g v4gVar = this.b;
        if (!g) {
            return v4gVar;
        }
        v4gVar.getClass();
        q6g.c.a(v4gVar.getClass()).a(v4gVar);
        v4gVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            v4g v4gVar = (v4g) this.a.h(4, null);
            q6g.c.a(v4gVar.getClass()).c(v4gVar, this.b);
            this.b = v4gVar;
        }
    }

    public final Object clone() {
        u4g u4gVar = (u4g) this.a.h(5, null);
        u4gVar.b = b();
        return u4gVar;
    }
}
