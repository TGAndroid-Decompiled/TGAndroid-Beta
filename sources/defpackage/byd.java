package defpackage;
public abstract class byd implements Cloneable {
    public final dyd a;
    public dyd b;
    public boolean c = false;

    public byd(dyd dydVar) {
        this.a = dydVar;
        this.b = (dyd) dydVar.a(4);
    }

    public final void a(dyd dydVar) {
        b();
        dyd dydVar2 = this.b;
        a9e a9eVar = a9e.c;
        a9eVar.getClass();
        a9eVar.a(dydVar2.getClass()).d(dydVar2, dydVar);
    }

    public final void b() {
        if (this.c) {
            dyd dydVar = (dyd) this.b.a(4);
            dyd dydVar2 = this.b;
            a9e a9eVar = a9e.c;
            a9eVar.getClass();
            a9eVar.a(dydVar.getClass()).d(dydVar, dydVar2);
            this.b = dydVar;
            this.c = false;
        }
    }

    public final dyd c() {
        boolean z = this.c;
        dyd dydVar = this.b;
        if (z) {
            return dydVar;
        }
        a9e a9eVar = a9e.c;
        a9eVar.getClass();
        a9eVar.a(dydVar.getClass()).b(dydVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        byd bydVar = (byd) this.a.a(5);
        bydVar.a(c());
        return bydVar;
    }
}
