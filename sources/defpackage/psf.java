package defpackage;
public abstract class psf implements Cloneable {
    public final qsf a;
    public qsf b;

    public psf(qsf qsfVar) {
        this.a = qsfVar;
        if (!qsfVar.g()) {
            this.b = (qsf) qsfVar.h(4, null);
        } else {
            jh6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.qsf a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.psf.a():qsf");
    }

    public final qsf b() {
        boolean g = this.b.g();
        qsf qsfVar = this.b;
        if (!g) {
            return qsfVar;
        }
        qsfVar.getClass();
        luf.c.a(qsfVar.getClass()).a(qsfVar);
        qsfVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            qsf qsfVar = (qsf) this.a.h(4, null);
            luf.c.a(qsfVar.getClass()).d(qsfVar, this.b);
            this.b = qsfVar;
        }
    }

    public final Object clone() {
        psf psfVar = (psf) this.a.h(5, null);
        psfVar.b = b();
        return psfVar;
    }
}
