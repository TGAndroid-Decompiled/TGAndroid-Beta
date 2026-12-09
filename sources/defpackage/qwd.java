package defpackage;
public abstract class qwd implements Cloneable {
    public final swd a;
    public swd b;
    public boolean c = false;

    public qwd(swd swdVar) {
        this.a = swdVar;
        this.b = (swd) swdVar.a(4);
    }

    public final void a(swd swdVar) {
        b();
        swd swdVar2 = this.b;
        p7e p7eVar = p7e.c;
        p7eVar.getClass();
        p7eVar.a(swdVar2.getClass()).d(swdVar2, swdVar);
    }

    public final void b() {
        if (this.c) {
            swd swdVar = (swd) this.b.a(4);
            swd swdVar2 = this.b;
            p7e p7eVar = p7e.c;
            p7eVar.getClass();
            p7eVar.a(swdVar.getClass()).d(swdVar, swdVar2);
            this.b = swdVar;
            this.c = false;
        }
    }

    public final swd c() {
        boolean z = this.c;
        swd swdVar = this.b;
        if (z) {
            return swdVar;
        }
        p7e p7eVar = p7e.c;
        p7eVar.getClass();
        p7eVar.a(swdVar.getClass()).b(swdVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        qwd qwdVar = (qwd) this.a.a(5);
        qwdVar.a(c());
        return qwdVar;
    }
}
