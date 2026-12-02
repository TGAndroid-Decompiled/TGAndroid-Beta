package defpackage;
public abstract class cqf implements Cloneable {
    public final dqf a;
    public dqf b;

    public cqf(dqf dqfVar) {
        this.a = dqfVar;
        if (!dqfVar.g()) {
            this.b = (dqf) dqfVar.h(4, null);
        } else {
            of6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.dqf a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cqf.a():dqf");
    }

    public final dqf b() {
        boolean g = this.b.g();
        dqf dqfVar = this.b;
        if (!g) {
            return dqfVar;
        }
        dqfVar.getClass();
        yrf.c.a(dqfVar.getClass()).a(dqfVar);
        dqfVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            dqf dqfVar = (dqf) this.a.h(4, null);
            yrf.c.a(dqfVar.getClass()).c(dqfVar, this.b);
            this.b = dqfVar;
        }
    }

    public final Object clone() {
        cqf cqfVar = (cqf) this.a.h(5, null);
        cqfVar.b = b();
        return cqfVar;
    }
}
