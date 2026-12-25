package defpackage;
public abstract class lre implements Cloneable {
    public final jte a;
    public jte b;

    public lre(jte jteVar) {
        this.a = jteVar;
        if (!jteVar.m()) {
            this.b = (jte) jteVar.d(4);
        } else {
            to6.k("Default instance must be immutable.");
            throw null;
        }
    }

    public final jte a() {
        boolean m = this.b.m();
        jte jteVar = this.b;
        if (m) {
            jteVar.getClass();
            o1f.c.a(jteVar.getClass()).zzf(jteVar);
            jteVar.j();
            jteVar = this.b;
        }
        jteVar.getClass();
        if (jte.c(jteVar, true)) {
            return jteVar;
        }
        throw new a5f();
    }

    public final void b() {
        if (!this.b.m()) {
            jte jteVar = (jte) this.a.d(4);
            o1f.c.a(jteVar.getClass()).zzg(jteVar, this.b);
            this.b = jteVar;
        }
    }

    public final Object clone() {
        lre lreVar = (lre) this.a.d(5);
        boolean m = this.b.m();
        jte jteVar = this.b;
        if (m) {
            jteVar.getClass();
            o1f.c.a(jteVar.getClass()).zzf(jteVar);
            jteVar.j();
            jteVar = this.b;
        }
        lreVar.b = jteVar;
        return lreVar;
    }
}
