package defpackage;
public abstract class ugi implements Cloneable {
    public final vgi a;
    public vgi b;

    public ugi(vgi vgiVar) {
        this.a = vgiVar;
        if (!vgiVar.g()) {
            this.b = (vgi) vgiVar.h(4, null);
        } else {
            ji6.l("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.vgi a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ugi.a():vgi");
    }

    public final vgi b() {
        boolean g = this.b.g();
        vgi vgiVar = this.b;
        if (!g) {
            return vgiVar;
        }
        vgiVar.getClass();
        qii.c.a(vgiVar.getClass()).a(vgiVar);
        vgiVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            vgi vgiVar = (vgi) this.a.h(4, null);
            qii.c.a(vgiVar.getClass()).c(vgiVar, this.b);
            this.b = vgiVar;
        }
    }

    public final Object clone() {
        ugi ugiVar = (ugi) this.a.h(5, null);
        ugiVar.b = b();
        return ugiVar;
    }
}
