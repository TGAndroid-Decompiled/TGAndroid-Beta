package defpackage;
public abstract class tde implements Cloneable {
    public final rfe a;
    public rfe b;

    public tde(rfe rfeVar) {
        this.a = rfeVar;
        if (!rfeVar.m()) {
            this.b = (rfe) rfeVar.d(4);
        } else {
            ih6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final rfe a() {
        boolean m = this.b.m();
        rfe rfeVar = this.b;
        if (m) {
            rfeVar.getClass();
            wne.c.a(rfeVar.getClass()).zzf(rfeVar);
            rfeVar.j();
            rfeVar = this.b;
        }
        rfeVar.getClass();
        if (rfe.c(rfeVar, true)) {
            return rfeVar;
        }
        throw new ire();
    }

    public final void b() {
        if (!this.b.m()) {
            rfe rfeVar = (rfe) this.a.d(4);
            wne.c.a(rfeVar.getClass()).zzg(rfeVar, this.b);
            this.b = rfeVar;
        }
    }

    public final Object clone() {
        tde tdeVar = (tde) this.a.d(5);
        boolean m = this.b.m();
        rfe rfeVar = this.b;
        if (m) {
            rfeVar.getClass();
            wne.c.a(rfeVar.getClass()).zzf(rfeVar);
            rfeVar.j();
            rfeVar = this.b;
        }
        tdeVar.b = rfeVar;
        return tdeVar;
    }
}
