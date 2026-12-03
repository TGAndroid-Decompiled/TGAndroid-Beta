package defpackage;
public abstract class bqf implements Cloneable {
    public final cqf a;
    public cqf b;

    public bqf(cqf cqfVar) {
        this.a = cqfVar;
        if (!cqfVar.g()) {
            this.b = (cqf) cqfVar.h(4, null);
        } else {
            nf6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.cqf a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bqf.a():cqf");
    }

    public final cqf b() {
        boolean g = this.b.g();
        cqf cqfVar = this.b;
        if (!g) {
            return cqfVar;
        }
        cqfVar.getClass();
        xrf.c.a(cqfVar.getClass()).a(cqfVar);
        cqfVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            cqf cqfVar = (cqf) this.a.h(4, null);
            xrf.c.a(cqfVar.getClass()).c(cqfVar, this.b);
            this.b = cqfVar;
        }
    }

    public final Object clone() {
        bqf bqfVar = (bqf) this.a.h(5, null);
        bqfVar.b = b();
        return bqfVar;
    }
}
