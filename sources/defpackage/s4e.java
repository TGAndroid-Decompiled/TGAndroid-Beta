package defpackage;
public final class s4e implements sj1 {
    public final npd a;

    public s4e(npd npdVar) {
        this.a = npdVar;
    }

    @Override
    public final void a(f7e f7eVar) {
        zkf.i(f7eVar, "channel must not be null");
    }

    @Override
    public final void b(f7e f7eVar) {
        zkf.i(f7eVar, "channel must not be null");
    }

    @Override
    public final void c(f7e f7eVar) {
        zkf.i(f7eVar, "channel must not be null");
    }

    @Override
    public final void d(f7e f7eVar) {
        zkf.i(f7eVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && s4e.class == obj.getClass() && this.a == ((s4e) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
