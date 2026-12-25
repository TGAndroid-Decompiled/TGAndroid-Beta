package defpackage;
public final class j3e implements qj1 {
    public final dod a;

    public j3e(dod dodVar) {
        this.a = dodVar;
    }

    @Override
    public final void a(w5e w5eVar) {
        rjf.i(w5eVar, "channel must not be null");
    }

    @Override
    public final void b(w5e w5eVar) {
        rjf.i(w5eVar, "channel must not be null");
    }

    @Override
    public final void c(w5e w5eVar) {
        rjf.i(w5eVar, "channel must not be null");
    }

    @Override
    public final void d(w5e w5eVar) {
        rjf.i(w5eVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && j3e.class == obj.getClass() && this.a == ((j3e) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
