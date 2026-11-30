package defpackage;
public abstract class l9e implements Cloneable {
    public final jbe a;
    public jbe b;

    public l9e(jbe jbeVar) {
        this.a = jbeVar;
        if (!jbeVar.m()) {
            this.b = (jbe) jbeVar.d(4);
        } else {
            wd6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final jbe a() {
        boolean m = this.b.m();
        jbe jbeVar = this.b;
        if (m) {
            jbeVar.getClass();
            pje.c.a(jbeVar.getClass()).zzf(jbeVar);
            jbeVar.j();
            jbeVar = this.b;
        }
        jbeVar.getClass();
        if (jbe.c(jbeVar, true)) {
            return jbeVar;
        }
        throw new bne();
    }

    public final void b() {
        if (!this.b.m()) {
            jbe jbeVar = (jbe) this.a.d(4);
            pje.c.a(jbeVar.getClass()).zzg(jbeVar, this.b);
            this.b = jbeVar;
        }
    }

    public final Object clone() {
        l9e l9eVar = (l9e) this.a.d(5);
        boolean m = this.b.m();
        jbe jbeVar = this.b;
        if (m) {
            jbeVar.getClass();
            pje.c.a(jbeVar.getClass()).zzf(jbeVar);
            jbeVar.j();
            jbeVar = this.b;
        }
        l9eVar.b = jbeVar;
        return l9eVar;
    }
}
