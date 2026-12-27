package defpackage;
public abstract class acg implements Cloneable {
    public final ydg a;
    public ydg b;

    public acg(ydg ydgVar) {
        this.a = ydgVar;
        if (!ydgVar.m()) {
            this.b = (ydg) ydgVar.d(4);
        } else {
            po6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final ydg a() {
        boolean m = this.b.m();
        ydg ydgVar = this.b;
        if (m) {
            ydgVar.getClass();
            dmg.c.a(ydgVar.getClass()).zzf(ydgVar);
            ydgVar.j();
            ydgVar = this.b;
        }
        ydgVar.getClass();
        if (ydg.c(ydgVar, true)) {
            return ydgVar;
        }
        throw new ppg();
    }

    public final void b() {
        if (!this.b.m()) {
            ydg ydgVar = (ydg) this.a.d(4);
            dmg.c.a(ydgVar.getClass()).zzg(ydgVar, this.b);
            this.b = ydgVar;
        }
    }

    public final Object clone() {
        acg acgVar = (acg) this.a.d(5);
        boolean m = this.b.m();
        ydg ydgVar = this.b;
        if (m) {
            ydgVar.getClass();
            dmg.c.a(ydgVar.getClass()).zzf(ydgVar);
            ydgVar.j();
            ydgVar = this.b;
        }
        acgVar.b = ydgVar;
        return acgVar;
    }
}
