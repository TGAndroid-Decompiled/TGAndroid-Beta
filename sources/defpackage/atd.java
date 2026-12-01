package defpackage;
public abstract class atd implements Cloneable {
    public final ctd a;
    public ctd b;
    public boolean c = false;

    public atd(ctd ctdVar) {
        this.a = ctdVar;
        this.b = (ctd) ctdVar.a(4);
    }

    public final void a(ctd ctdVar) {
        b();
        ctd ctdVar2 = this.b;
        z3e z3eVar = z3e.c;
        z3eVar.getClass();
        z3eVar.a(ctdVar2.getClass()).d(ctdVar2, ctdVar);
    }

    public final void b() {
        if (this.c) {
            ctd ctdVar = (ctd) this.b.a(4);
            ctd ctdVar2 = this.b;
            z3e z3eVar = z3e.c;
            z3eVar.getClass();
            z3eVar.a(ctdVar.getClass()).d(ctdVar, ctdVar2);
            this.b = ctdVar;
            this.c = false;
        }
    }

    public final ctd c() {
        boolean z = this.c;
        ctd ctdVar = this.b;
        if (z) {
            return ctdVar;
        }
        z3e z3eVar = z3e.c;
        z3eVar.getClass();
        z3eVar.a(ctdVar.getClass()).b(ctdVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        atd atdVar = (atd) this.a.a(5);
        atdVar.a(c());
        return atdVar;
    }
}
