package defpackage;
public abstract class fqe implements Cloneable {
    public final dse a;
    public dse b;

    public fqe(dse dseVar) {
        this.a = dseVar;
        if (!dseVar.m()) {
            this.b = (dse) dseVar.d(4);
        } else {
            nn6.k("Default instance must be immutable.");
            throw null;
        }
    }

    public final dse a() {
        boolean m = this.b.m();
        dse dseVar = this.b;
        if (m) {
            dseVar.getClass();
            j0f.c.a(dseVar.getClass()).zzf(dseVar);
            dseVar.j();
            dseVar = this.b;
        }
        dseVar.getClass();
        if (dse.c(dseVar, true)) {
            return dseVar;
        }
        throw new w3f();
    }

    public final void b() {
        if (!this.b.m()) {
            dse dseVar = (dse) this.a.d(4);
            j0f.c.a(dseVar.getClass()).zzg(dseVar, this.b);
            this.b = dseVar;
        }
    }

    public final Object clone() {
        fqe fqeVar = (fqe) this.a.d(5);
        boolean m = this.b.m();
        dse dseVar = this.b;
        if (m) {
            dseVar.getClass();
            j0f.c.a(dseVar.getClass()).zzf(dseVar);
            dseVar.j();
            dseVar = this.b;
        }
        fqeVar.b = dseVar;
        return fqeVar;
    }
}
