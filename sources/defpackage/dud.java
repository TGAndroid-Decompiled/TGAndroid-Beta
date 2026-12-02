package defpackage;
public abstract class dud implements Cloneable {
    public final fud a;
    public fud b;
    public boolean c = false;

    public dud(fud fudVar) {
        this.a = fudVar;
        this.b = (fud) fudVar.a(4);
    }

    public final void a(fud fudVar) {
        b();
        fud fudVar2 = this.b;
        c5e c5eVar = c5e.c;
        c5eVar.getClass();
        c5eVar.a(fudVar2.getClass()).d(fudVar2, fudVar);
    }

    public final void b() {
        if (this.c) {
            fud fudVar = (fud) this.b.a(4);
            fud fudVar2 = this.b;
            c5e c5eVar = c5e.c;
            c5eVar.getClass();
            c5eVar.a(fudVar.getClass()).d(fudVar, fudVar2);
            this.b = fudVar;
            this.c = false;
        }
    }

    public final fud c() {
        boolean z = this.c;
        fud fudVar = this.b;
        if (z) {
            return fudVar;
        }
        c5e c5eVar = c5e.c;
        c5eVar.getClass();
        c5eVar.a(fudVar.getClass()).b(fudVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        dud dudVar = (dud) this.a.a(5);
        dudVar.a(c());
        return dudVar;
    }
}
