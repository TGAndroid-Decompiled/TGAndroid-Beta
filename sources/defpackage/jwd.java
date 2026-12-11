package defpackage;
public abstract class jwd implements Cloneable {
    public final lwd a;
    public lwd b;
    public boolean c = false;

    public jwd(lwd lwdVar) {
        this.a = lwdVar;
        this.b = (lwd) lwdVar.a(4);
    }

    public final void a(lwd lwdVar) {
        b();
        lwd lwdVar2 = this.b;
        i7e i7eVar = i7e.c;
        i7eVar.getClass();
        i7eVar.a(lwdVar2.getClass()).d(lwdVar2, lwdVar);
    }

    public final void b() {
        if (this.c) {
            lwd lwdVar = (lwd) this.b.a(4);
            lwd lwdVar2 = this.b;
            i7e i7eVar = i7e.c;
            i7eVar.getClass();
            i7eVar.a(lwdVar.getClass()).d(lwdVar, lwdVar2);
            this.b = lwdVar;
            this.c = false;
        }
    }

    public final lwd c() {
        boolean z = this.c;
        lwd lwdVar = this.b;
        if (z) {
            return lwdVar;
        }
        i7e i7eVar = i7e.c;
        i7eVar.getClass();
        i7eVar.a(lwdVar.getClass()).b(lwdVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        jwd jwdVar = (jwd) this.a.a(5);
        jwdVar.a(c());
        return jwdVar;
    }
}
