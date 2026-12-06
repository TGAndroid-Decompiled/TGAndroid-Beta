package defpackage;
public abstract class hde implements Cloneable {
    public final ffe a;
    public ffe b;

    public hde(ffe ffeVar) {
        this.a = ffeVar;
        if (!ffeVar.m()) {
            this.b = (ffe) ffeVar.d(4);
        } else {
            eg6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final ffe a() {
        boolean m = this.b.m();
        ffe ffeVar = this.b;
        if (m) {
            ffeVar.getClass();
            lne.c.a(ffeVar.getClass()).zzf(ffeVar);
            ffeVar.j();
            ffeVar = this.b;
        }
        ffeVar.getClass();
        if (ffe.c(ffeVar, true)) {
            return ffeVar;
        }
        throw new xqe();
    }

    public final void b() {
        if (!this.b.m()) {
            ffe ffeVar = (ffe) this.a.d(4);
            lne.c.a(ffeVar.getClass()).zzg(ffeVar, this.b);
            this.b = ffeVar;
        }
    }

    public final Object clone() {
        hde hdeVar = (hde) this.a.d(5);
        boolean m = this.b.m();
        ffe ffeVar = this.b;
        if (m) {
            ffeVar.getClass();
            lne.c.a(ffeVar.getClass()).zzf(ffeVar);
            ffeVar.j();
            ffeVar = this.b;
        }
        hdeVar.b = ffeVar;
        return hdeVar;
    }
}
