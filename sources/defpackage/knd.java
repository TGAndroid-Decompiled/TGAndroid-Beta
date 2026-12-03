package defpackage;
public final class knd implements qh1 {
    public final bkd a;

    public knd(bkd bkdVar) {
        this.a = bkdVar;
    }

    @Override
    public final void a(ypd ypdVar) {
        u2f.i(ypdVar, "channel must not be null");
    }

    @Override
    public final void b(ypd ypdVar) {
        u2f.i(ypdVar, "channel must not be null");
    }

    @Override
    public final void c(ypd ypdVar) {
        u2f.i(ypdVar, "channel must not be null");
    }

    @Override
    public final void d(ypd ypdVar) {
        u2f.i(ypdVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && knd.class == obj.getClass() && this.a == ((knd) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
