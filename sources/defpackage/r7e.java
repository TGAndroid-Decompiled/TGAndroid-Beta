package defpackage;
public abstract class r7e implements Cloneable {
    public final p9e a;
    public p9e b;

    public r7e(p9e p9eVar) {
        this.a = p9eVar;
        if (!p9eVar.m()) {
            this.b = (p9e) p9eVar.d(4);
        } else {
            kr5.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final p9e a() {
        boolean m = this.b.m();
        p9e p9eVar = this.b;
        if (m) {
            p9eVar.getClass();
            whe.c.a(p9eVar.getClass()).zzf(p9eVar);
            p9eVar.j();
            p9eVar = this.b;
        }
        p9eVar.getClass();
        if (p9e.c(p9eVar, true)) {
            return p9eVar;
        }
        throw new jle();
    }

    public final void b() {
        if (!this.b.m()) {
            p9e p9eVar = (p9e) this.a.d(4);
            whe.c.a(p9eVar.getClass()).zzg(p9eVar, this.b);
            this.b = p9eVar;
        }
    }

    public final Object clone() {
        r7e r7eVar = (r7e) this.a.d(5);
        boolean m = this.b.m();
        p9e p9eVar = this.b;
        if (m) {
            p9eVar.getClass();
            whe.c.a(p9eVar.getClass()).zzf(p9eVar);
            p9eVar.j();
            p9eVar = this.b;
        }
        r7eVar.b = p9eVar;
        return r7eVar;
    }
}
