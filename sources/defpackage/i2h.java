package defpackage;
public abstract class i2h implements Cloneable {
    public final g4h a;
    public g4h b;

    public i2h(g4h g4hVar) {
        this.a = g4hVar;
        if (!g4hVar.m()) {
            this.b = (g4h) g4hVar.d(4);
        } else {
            ji6.l("Default instance must be immutable.");
            throw null;
        }
    }

    public final g4h a() {
        boolean m = this.b.m();
        g4h g4hVar = this.b;
        if (m) {
            g4hVar.getClass();
            kch.c.a(g4hVar.getClass()).zzf(g4hVar);
            g4hVar.j();
            g4hVar = this.b;
        }
        g4hVar.getClass();
        if (g4h.c(g4hVar, true)) {
            return g4hVar;
        }
        throw new wfh();
    }

    public final void b() {
        if (!this.b.m()) {
            g4h g4hVar = (g4h) this.a.d(4);
            kch.c.a(g4hVar.getClass()).zzg(g4hVar, this.b);
            this.b = g4hVar;
        }
    }

    public final Object clone() {
        i2h i2hVar = (i2h) this.a.d(5);
        boolean m = this.b.m();
        g4h g4hVar = this.b;
        if (m) {
            g4hVar.getClass();
            kch.c.a(g4hVar.getClass()).zzf(g4hVar);
            g4hVar.j();
            g4hVar = this.b;
        }
        i2hVar.b = g4hVar;
        return i2hVar;
    }
}
