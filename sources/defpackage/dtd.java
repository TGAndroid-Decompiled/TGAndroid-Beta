package defpackage;
public abstract class dtd implements Cloneable {
    public final ftd a;
    public ftd b;
    public boolean c = false;

    public dtd(ftd ftdVar) {
        this.a = ftdVar;
        this.b = (ftd) ftdVar.a(4);
    }

    public final void a(ftd ftdVar) {
        b();
        ftd ftdVar2 = this.b;
        c4e c4eVar = c4e.c;
        c4eVar.getClass();
        c4eVar.a(ftdVar2.getClass()).d(ftdVar2, ftdVar);
    }

    public final void b() {
        if (this.c) {
            ftd ftdVar = (ftd) this.b.a(4);
            ftd ftdVar2 = this.b;
            c4e c4eVar = c4e.c;
            c4eVar.getClass();
            c4eVar.a(ftdVar.getClass()).d(ftdVar, ftdVar2);
            this.b = ftdVar;
            this.c = false;
        }
    }

    public final ftd c() {
        boolean z = this.c;
        ftd ftdVar = this.b;
        if (z) {
            return ftdVar;
        }
        c4e c4eVar = c4e.c;
        c4eVar.getClass();
        c4eVar.a(ftdVar.getClass()).b(ftdVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        dtd dtdVar = (dtd) this.a.a(5);
        dtdVar.a(c());
        return dtdVar;
    }
}
