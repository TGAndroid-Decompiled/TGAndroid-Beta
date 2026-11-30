package defpackage;
public abstract class hqd implements Cloneable {
    public final jqd a;
    public jqd b;
    public boolean c = false;

    public hqd(jqd jqdVar) {
        this.a = jqdVar;
        this.b = (jqd) jqdVar.a(4);
    }

    public final void a(jqd jqdVar) {
        b();
        jqd jqdVar2 = this.b;
        g1e g1eVar = g1e.c;
        g1eVar.getClass();
        g1eVar.a(jqdVar2.getClass()).d(jqdVar2, jqdVar);
    }

    public final void b() {
        if (this.c) {
            jqd jqdVar = (jqd) this.b.a(4);
            jqd jqdVar2 = this.b;
            g1e g1eVar = g1e.c;
            g1eVar.getClass();
            g1eVar.a(jqdVar.getClass()).d(jqdVar, jqdVar2);
            this.b = jqdVar;
            this.c = false;
        }
    }

    public final jqd c() {
        boolean z = this.c;
        jqd jqdVar = this.b;
        if (z) {
            return jqdVar;
        }
        g1e g1eVar = g1e.c;
        g1eVar.getClass();
        g1eVar.a(jqdVar.getClass()).b(jqdVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        hqd hqdVar = (hqd) this.a.a(5);
        hqdVar.a(c());
        return hqdVar;
    }
}
