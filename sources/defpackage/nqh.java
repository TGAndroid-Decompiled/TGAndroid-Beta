package defpackage;
public abstract class nqh implements Cloneable {
    public final oqh a;
    public oqh b;

    public nqh(oqh oqhVar) {
        this.a = oqhVar;
        if (!oqhVar.g()) {
            this.b = (oqh) oqhVar.h(4, null);
        } else {
            po6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.oqh a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nqh.a():oqh");
    }

    public final oqh b() {
        boolean g = this.b.g();
        oqh oqhVar = this.b;
        if (!g) {
            return oqhVar;
        }
        oqhVar.getClass();
        jsh.c.a(oqhVar.getClass()).a(oqhVar);
        oqhVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            oqh oqhVar = (oqh) this.a.h(4, null);
            jsh.c.a(oqhVar.getClass()).d(oqhVar, this.b);
            this.b = oqhVar;
        }
    }

    public final Object clone() {
        nqh nqhVar = (nqh) this.a.h(5, null);
        nqhVar.b = b();
        return nqhVar;
    }
}
