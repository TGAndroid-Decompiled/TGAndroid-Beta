package defpackage;
public abstract class ouf implements Cloneable {
    public final puf a;
    public puf b;

    public ouf(puf pufVar) {
        this.a = pufVar;
        if (!pufVar.g()) {
            this.b = (puf) pufVar.h(4, null);
        } else {
            ji6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.puf a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ouf.a():puf");
    }

    public final puf b() {
        boolean g = this.b.g();
        puf pufVar = this.b;
        if (!g) {
            return pufVar;
        }
        pufVar.getClass();
        kwf.c.a(pufVar.getClass()).a(pufVar);
        pufVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            puf pufVar = (puf) this.a.h(4, null);
            kwf.c.a(pufVar.getClass()).c(pufVar, this.b);
            this.b = pufVar;
        }
    }

    public final Object clone() {
        ouf oufVar = (ouf) this.a.h(5, null);
        oufVar.b = b();
        return oufVar;
    }
}
