package defpackage;
public abstract class aee implements Cloneable {
    public final yfe a;
    public yfe b;

    public aee(yfe yfeVar) {
        this.a = yfeVar;
        if (!yfeVar.m()) {
            this.b = (yfe) yfeVar.d(4);
        } else {
            jh6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final yfe a() {
        boolean m = this.b.m();
        yfe yfeVar = this.b;
        if (m) {
            yfeVar.getClass();
            eoe.c.a(yfeVar.getClass()).zzf(yfeVar);
            yfeVar.j();
            yfeVar = this.b;
        }
        yfeVar.getClass();
        if (yfe.c(yfeVar, true)) {
            return yfeVar;
        }
        throw new qre();
    }

    public final void b() {
        if (!this.b.m()) {
            yfe yfeVar = (yfe) this.a.d(4);
            eoe.c.a(yfeVar.getClass()).zzg(yfeVar, this.b);
            this.b = yfeVar;
        }
    }

    public final Object clone() {
        aee aeeVar = (aee) this.a.d(5);
        boolean m = this.b.m();
        yfe yfeVar = this.b;
        if (m) {
            yfeVar.getClass();
            eoe.c.a(yfeVar.getClass()).zzf(yfeVar);
            yfeVar.j();
            yfeVar = this.b;
        }
        aeeVar.b = yfeVar;
        return aeeVar;
    }
}
