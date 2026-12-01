package defpackage;
public abstract class kae implements Cloneable {
    public final ice a;
    public ice b;

    public kae(ice iceVar) {
        this.a = iceVar;
        if (!iceVar.m()) {
            this.b = (ice) iceVar.d(4);
        } else {
            te6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final ice a() {
        boolean m = this.b.m();
        ice iceVar = this.b;
        if (m) {
            iceVar.getClass();
            oke.c.a(iceVar.getClass()).zzf(iceVar);
            iceVar.j();
            iceVar = this.b;
        }
        iceVar.getClass();
        if (ice.c(iceVar, true)) {
            return iceVar;
        }
        throw new aoe();
    }

    public final void b() {
        if (!this.b.m()) {
            ice iceVar = (ice) this.a.d(4);
            oke.c.a(iceVar.getClass()).zzg(iceVar, this.b);
            this.b = iceVar;
        }
    }

    public final Object clone() {
        kae kaeVar = (kae) this.a.d(5);
        boolean m = this.b.m();
        ice iceVar = this.b;
        if (m) {
            iceVar.getClass();
            oke.c.a(iceVar.getClass()).zzf(iceVar);
            iceVar.j();
            iceVar = this.b;
        }
        kaeVar.b = iceVar;
        return kaeVar;
    }
}
