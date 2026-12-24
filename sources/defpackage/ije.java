package defpackage;
public abstract class ije implements Cloneable {
    public final gle a;
    public gle b;

    public ije(gle gleVar) {
        this.a = gleVar;
        if (!gleVar.m()) {
            this.b = (gle) gleVar.d(4);
        } else {
            vi6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final gle a() {
        boolean m = this.b.m();
        gle gleVar = this.b;
        if (m) {
            gleVar.getClass();
            lte.c.a(gleVar.getClass()).zzf(gleVar);
            gleVar.j();
            gleVar = this.b;
        }
        gleVar.getClass();
        if (gle.c(gleVar, true)) {
            return gleVar;
        }
        throw new xwe();
    }

    public final void b() {
        if (!this.b.m()) {
            gle gleVar = (gle) this.a.d(4);
            lte.c.a(gleVar.getClass()).zzg(gleVar, this.b);
            this.b = gleVar;
        }
    }

    public final Object clone() {
        ije ijeVar = (ije) this.a.d(5);
        boolean m = this.b.m();
        gle gleVar = this.b;
        if (m) {
            gleVar.getClass();
            lte.c.a(gleVar.getClass()).zzf(gleVar);
            gleVar.j();
            gleVar = this.b;
        }
        ijeVar.b = gleVar;
        return ijeVar;
    }
}
