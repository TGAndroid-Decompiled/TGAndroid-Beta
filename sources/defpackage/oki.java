package defpackage;
public abstract class oki implements Cloneable {
    public final pki a;
    public pki b;

    public oki(pki pkiVar) {
        this.a = pkiVar;
        if (!pkiVar.g()) {
            this.b = (pki) pkiVar.h(4, null);
        } else {
            ej6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.pki a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oki.a():pki");
    }

    public final pki b() {
        boolean g = this.b.g();
        pki pkiVar = this.b;
        if (!g) {
            return pkiVar;
        }
        pkiVar.getClass();
        kmi.c.a(pkiVar.getClass()).a(pkiVar);
        pkiVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            pki pkiVar = (pki) this.a.h(4, null);
            kmi.c.a(pkiVar.getClass()).c(pkiVar, this.b);
            this.b = pkiVar;
        }
    }

    public final Object clone() {
        oki okiVar = (oki) this.a.h(5, null);
        okiVar.b = b();
        return okiVar;
    }
}
