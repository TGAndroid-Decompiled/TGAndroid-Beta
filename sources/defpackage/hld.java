package defpackage;
public final class hld implements qg1 {
    public final zhd a;

    public hld(zhd zhdVar) {
        this.a = zhdVar;
    }

    @Override
    public final void a(und undVar) {
        r0f.i(undVar, "channel must not be null");
    }

    @Override
    public final void b(und undVar) {
        r0f.i(undVar, "channel must not be null");
    }

    @Override
    public final void c(und undVar) {
        r0f.i(undVar, "channel must not be null");
    }

    @Override
    public final void d(und undVar) {
        r0f.i(undVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hld.class == obj.getClass() && this.a == ((hld) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
