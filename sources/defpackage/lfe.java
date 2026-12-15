package defpackage;
public abstract class lfe implements Cloneable {
    public final jhe a;
    public jhe b;

    public lfe(jhe jheVar) {
        this.a = jheVar;
        if (!jheVar.m()) {
            this.b = (jhe) jheVar.d(4);
        } else {
            ei6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final jhe a() {
        boolean m = this.b.m();
        jhe jheVar = this.b;
        if (m) {
            jheVar.getClass();
            ppe.c.a(jheVar.getClass()).zzf(jheVar);
            jheVar.j();
            jheVar = this.b;
        }
        jheVar.getClass();
        if (jhe.c(jheVar, true)) {
            return jheVar;
        }
        throw new bte();
    }

    public final void b() {
        if (!this.b.m()) {
            jhe jheVar = (jhe) this.a.d(4);
            ppe.c.a(jheVar.getClass()).zzg(jheVar, this.b);
            this.b = jheVar;
        }
    }

    public final Object clone() {
        lfe lfeVar = (lfe) this.a.d(5);
        boolean m = this.b.m();
        jhe jheVar = this.b;
        if (m) {
            jheVar.getClass();
            ppe.c.a(jheVar.getClass()).zzf(jheVar);
            jheVar.j();
            jheVar = this.b;
        }
        lfeVar.b = jheVar;
        return lfeVar;
    }
}
