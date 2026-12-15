package defpackage;
public abstract class pyd implements Cloneable {
    public final ryd a;
    public ryd b;
    public boolean c = false;

    public pyd(ryd rydVar) {
        this.a = rydVar;
        this.b = (ryd) rydVar.a(4);
    }

    public final void a(ryd rydVar) {
        b();
        ryd rydVar2 = this.b;
        o9e o9eVar = o9e.c;
        o9eVar.getClass();
        o9eVar.a(rydVar2.getClass()).d(rydVar2, rydVar);
    }

    public final void b() {
        if (this.c) {
            ryd rydVar = (ryd) this.b.a(4);
            ryd rydVar2 = this.b;
            o9e o9eVar = o9e.c;
            o9eVar.getClass();
            o9eVar.a(rydVar.getClass()).d(rydVar, rydVar2);
            this.b = rydVar;
            this.c = false;
        }
    }

    public final ryd c() {
        boolean z = this.c;
        ryd rydVar = this.b;
        if (z) {
            return rydVar;
        }
        o9e o9eVar = o9e.c;
        o9eVar.getClass();
        o9eVar.a(rydVar.getClass()).b(rydVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        pyd pydVar = (pyd) this.a.a(5);
        pydVar.a(c());
        return pydVar;
    }
}
