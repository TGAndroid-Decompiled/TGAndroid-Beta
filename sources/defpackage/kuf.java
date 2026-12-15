package defpackage;
public abstract class kuf implements Cloneable {
    public final luf a;
    public luf b;

    public kuf(luf lufVar) {
        this.a = lufVar;
        if (!lufVar.g()) {
            this.b = (luf) lufVar.h(4, null);
        } else {
            gi6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.luf a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kuf.a():luf");
    }

    public final luf b() {
        boolean g = this.b.g();
        luf lufVar = this.b;
        if (!g) {
            return lufVar;
        }
        lufVar.getClass();
        gwf.c.a(lufVar.getClass()).a(lufVar);
        lufVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            luf lufVar = (luf) this.a.h(4, null);
            gwf.c.a(lufVar.getClass()).c(lufVar, this.b);
            this.b = lufVar;
        }
    }

    public final Object clone() {
        kuf kufVar = (kuf) this.a.h(5, null);
        kufVar.b = b();
        return kufVar;
    }
}
