package defpackage;
public abstract class lyd implements Cloneable {
    public final nyd a;
    public nyd b;
    public boolean c = false;

    public lyd(nyd nydVar) {
        this.a = nydVar;
        this.b = (nyd) nydVar.a(4);
    }

    public final void a(nyd nydVar) {
        b();
        nyd nydVar2 = this.b;
        k9e k9eVar = k9e.c;
        k9eVar.getClass();
        k9eVar.a(nydVar2.getClass()).d(nydVar2, nydVar);
    }

    public final void b() {
        if (this.c) {
            nyd nydVar = (nyd) this.b.a(4);
            nyd nydVar2 = this.b;
            k9e k9eVar = k9e.c;
            k9eVar.getClass();
            k9eVar.a(nydVar.getClass()).d(nydVar, nydVar2);
            this.b = nydVar;
            this.c = false;
        }
    }

    public final nyd c() {
        boolean z = this.c;
        nyd nydVar = this.b;
        if (z) {
            return nydVar;
        }
        k9e k9eVar = k9e.c;
        k9eVar.getClass();
        k9eVar.a(nydVar.getClass()).b(nydVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        lyd lydVar = (lyd) this.a.a(5);
        lydVar.a(c());
        return lydVar;
    }
}
