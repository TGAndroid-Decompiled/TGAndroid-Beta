package defpackage;
public final class e2e implements ui1 {
    public final ymd a;

    public e2e(ymd ymdVar) {
        this.a = ymdVar;
    }

    @Override
    public final void a(q4e q4eVar) {
        mif.i(q4eVar, "channel must not be null");
    }

    @Override
    public final void b(q4e q4eVar) {
        mif.i(q4eVar, "channel must not be null");
    }

    @Override
    public final void c(q4e q4eVar) {
        mif.i(q4eVar, "channel must not be null");
    }

    @Override
    public final void d(q4e q4eVar) {
        mif.i(q4eVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e2e.class == obj.getClass() && this.a == ((e2e) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
