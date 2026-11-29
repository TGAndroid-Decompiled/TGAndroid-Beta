package defpackage;
public abstract class tmf implements Cloneable {
    public final umf a;
    public umf b;

    public tmf(umf umfVar) {
        this.a = umfVar;
        if (!umfVar.g()) {
            this.b = (umf) umfVar.h(4, null);
        } else {
            no5.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.umf a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tmf.a():umf");
    }

    public final umf b() {
        boolean g = this.b.g();
        umf umfVar = this.b;
        if (!g) {
            return umfVar;
        }
        umfVar.getClass();
        pof.c.a(umfVar.getClass()).a(umfVar);
        umfVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            umf umfVar = (umf) this.a.h(4, null);
            pof.c.a(umfVar.getClass()).c(umfVar, this.b);
            this.b = umfVar;
        }
    }

    public final Object clone() {
        tmf tmfVar = (tmf) this.a.h(5, null);
        tmfVar.b = b();
        return tmfVar;
    }
}
