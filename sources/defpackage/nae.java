package defpackage;
public abstract class nae implements Cloneable {
    public final lce a;
    public lce b;

    public nae(lce lceVar) {
        this.a = lceVar;
        if (!lceVar.m()) {
            this.b = (lce) lceVar.d(4);
        } else {
            ue6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final lce a() {
        boolean m = this.b.m();
        lce lceVar = this.b;
        if (m) {
            lceVar.getClass();
            rke.c.a(lceVar.getClass()).zzf(lceVar);
            lceVar.j();
            lceVar = this.b;
        }
        lceVar.getClass();
        if (lce.c(lceVar, true)) {
            return lceVar;
        }
        throw new doe();
    }

    public final void b() {
        if (!this.b.m()) {
            lce lceVar = (lce) this.a.d(4);
            rke.c.a(lceVar.getClass()).zzg(lceVar, this.b);
            this.b = lceVar;
        }
    }

    public final Object clone() {
        nae naeVar = (nae) this.a.d(5);
        boolean m = this.b.m();
        lce lceVar = this.b;
        if (m) {
            lceVar.getClass();
            rke.c.a(lceVar.getClass()).zzf(lceVar);
            lceVar.j();
            lceVar = this.b;
        }
        naeVar.b = lceVar;
        return naeVar;
    }
}
