package defpackage;
public abstract class tqd implements Cloneable {
    public final vqd a;
    public vqd b;
    public boolean c = false;

    public tqd(vqd vqdVar) {
        this.a = vqdVar;
        this.b = (vqd) vqdVar.a(4);
    }

    public final void a(vqd vqdVar) {
        b();
        vqd vqdVar2 = this.b;
        t1e t1eVar = t1e.c;
        t1eVar.getClass();
        t1eVar.a(vqdVar2.getClass()).d(vqdVar2, vqdVar);
    }

    public final void b() {
        if (this.c) {
            vqd vqdVar = (vqd) this.b.a(4);
            vqd vqdVar2 = this.b;
            t1e t1eVar = t1e.c;
            t1eVar.getClass();
            t1eVar.a(vqdVar.getClass()).d(vqdVar, vqdVar2);
            this.b = vqdVar;
            this.c = false;
        }
    }

    public final vqd c() {
        boolean z = this.c;
        vqd vqdVar = this.b;
        if (z) {
            return vqdVar;
        }
        t1e t1eVar = t1e.c;
        t1eVar.getClass();
        t1eVar.a(vqdVar.getClass()).b(vqdVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        tqd tqdVar = (tqd) this.a.a(5);
        tqdVar.a(c());
        return tqdVar;
    }
}
