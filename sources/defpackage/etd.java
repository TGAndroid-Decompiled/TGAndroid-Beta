package defpackage;
public abstract class etd implements Cloneable {
    public final gtd a;
    public gtd b;
    public boolean c = false;

    public etd(gtd gtdVar) {
        this.a = gtdVar;
        this.b = (gtd) gtdVar.a(4);
    }

    public final void a(gtd gtdVar) {
        b();
        gtd gtdVar2 = this.b;
        d4e d4eVar = d4e.c;
        d4eVar.getClass();
        d4eVar.a(gtdVar2.getClass()).d(gtdVar2, gtdVar);
    }

    public final void b() {
        if (this.c) {
            gtd gtdVar = (gtd) this.b.a(4);
            gtd gtdVar2 = this.b;
            d4e d4eVar = d4e.c;
            d4eVar.getClass();
            d4eVar.a(gtdVar.getClass()).d(gtdVar, gtdVar2);
            this.b = gtdVar;
            this.c = false;
        }
    }

    public final gtd c() {
        boolean z = this.c;
        gtd gtdVar = this.b;
        if (z) {
            return gtdVar;
        }
        d4e d4eVar = d4e.c;
        d4eVar.getClass();
        d4eVar.a(gtdVar.getClass()).b(gtdVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        etd etdVar = (etd) this.a.a(5);
        etdVar.a(c());
        return etdVar;
    }
}
