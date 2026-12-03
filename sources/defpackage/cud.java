package defpackage;
public abstract class cud implements Cloneable {
    public final eud a;
    public eud b;
    public boolean c = false;

    public cud(eud eudVar) {
        this.a = eudVar;
        this.b = (eud) eudVar.a(4);
    }

    public final void a(eud eudVar) {
        b();
        eud eudVar2 = this.b;
        b5e b5eVar = b5e.c;
        b5eVar.getClass();
        b5eVar.a(eudVar2.getClass()).d(eudVar2, eudVar);
    }

    public final void b() {
        if (this.c) {
            eud eudVar = (eud) this.b.a(4);
            eud eudVar2 = this.b;
            b5e b5eVar = b5e.c;
            b5eVar.getClass();
            b5eVar.a(eudVar.getClass()).d(eudVar, eudVar2);
            this.b = eudVar;
            this.c = false;
        }
    }

    public final eud c() {
        boolean z = this.c;
        eud eudVar = this.b;
        if (z) {
            return eudVar;
        }
        b5e b5eVar = b5e.c;
        b5eVar.getClass();
        b5eVar.a(eudVar.getClass()).b(eudVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        cud cudVar = (cud) this.a.a(5);
        cudVar.a(c());
        return cudVar;
    }
}
