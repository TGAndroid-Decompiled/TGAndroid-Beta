package defpackage;
public abstract class muf implements Cloneable {
    public final nuf a;
    public nuf b;

    public muf(nuf nufVar) {
        this.a = nufVar;
        if (!nufVar.g()) {
            this.b = (nuf) nufVar.h(4, null);
        } else {
            hi6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final defpackage.nuf a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.muf.a():nuf");
    }

    public final nuf b() {
        boolean g = this.b.g();
        nuf nufVar = this.b;
        if (!g) {
            return nufVar;
        }
        nufVar.getClass();
        iwf.c.a(nufVar.getClass()).a(nufVar);
        nufVar.d();
        return this.b;
    }

    public final void c() {
        if (!this.b.g()) {
            nuf nufVar = (nuf) this.a.h(4, null);
            iwf.c.a(nufVar.getClass()).c(nufVar, this.b);
            this.b = nufVar;
        }
    }

    public final Object clone() {
        muf mufVar = (muf) this.a.h(5, null);
        mufVar.b = b();
        return mufVar;
    }
}
