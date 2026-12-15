package defpackage;
public abstract class nyd implements Cloneable {
    public final pyd a;
    public pyd b;
    public boolean c = false;

    public nyd(pyd pydVar) {
        this.a = pydVar;
        this.b = (pyd) pydVar.a(4);
    }

    public final void a(pyd pydVar) {
        b();
        pyd pydVar2 = this.b;
        m9e m9eVar = m9e.c;
        m9eVar.getClass();
        m9eVar.a(pydVar2.getClass()).d(pydVar2, pydVar);
    }

    public final void b() {
        if (this.c) {
            pyd pydVar = (pyd) this.b.a(4);
            pyd pydVar2 = this.b;
            m9e m9eVar = m9e.c;
            m9eVar.getClass();
            m9eVar.a(pydVar.getClass()).d(pydVar, pydVar2);
            this.b = pydVar;
            this.c = false;
        }
    }

    public final pyd c() {
        boolean z = this.c;
        pyd pydVar = this.b;
        if (z) {
            return pydVar;
        }
        m9e m9eVar = m9e.c;
        m9eVar.getClass();
        m9eVar.a(pydVar.getClass()).b(pydVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        nyd nydVar = (nyd) this.a.a(5);
        nydVar.a(c());
        return nydVar;
    }
}
