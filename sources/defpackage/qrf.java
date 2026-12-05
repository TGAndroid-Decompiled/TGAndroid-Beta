package defpackage;
public abstract class qrf implements Cloneable {
    public final rrf a;
    public rrf b;

    public qrf(rrf rrfVar) {
        this.a = rrfVar;
        if (!rrfVar.g()) {
            this.b = (rrf) rrfVar.h(4, null);
        } else {
            zf6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.rrf a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qrf.a():rrf");
    }

    public final rrf b() {
        boolean g = this.b.g();
        rrf rrfVar = this.b;
        if (!g) {
            return rrfVar;
        }
        rrfVar.getClass();
        mtf.c.a(rrfVar.getClass()).a(rrfVar);
        rrfVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            rrf rrfVar = (rrf) this.a.h(4, null);
            mtf.c.a(rrfVar.getClass()).c(rrfVar, this.b);
            this.b = rrfVar;
        }
    }

    public final Object clone() {
        qrf qrfVar = (qrf) this.a.h(5, null);
        qrfVar.b = b();
        return qrfVar;
    }
}
