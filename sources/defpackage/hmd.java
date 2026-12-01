package defpackage;
public final class hmd implements ch1 {
    public final zid a;

    public hmd(zid zidVar) {
        this.a = zidVar;
    }

    @Override
    public final void a(vod vodVar) {
        t1f.i(vodVar, "channel must not be null");
    }

    @Override
    public final void b(vod vodVar) {
        t1f.i(vodVar, "channel must not be null");
    }

    @Override
    public final void c(vod vodVar) {
        t1f.i(vodVar, "channel must not be null");
    }

    @Override
    public final void d(vod vodVar) {
        t1f.i(vodVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hmd.class == obj.getClass() && this.a == ((hmd) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
