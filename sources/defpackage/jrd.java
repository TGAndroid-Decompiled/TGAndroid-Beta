package defpackage;
public final class jrd implements ai1 {
    public final bod a;

    public jrd(bod bodVar) {
        this.a = bodVar;
    }

    @Override
    public final void a(wtd wtdVar) {
        z6f.i(wtdVar, "channel must not be null");
    }

    @Override
    public final void b(wtd wtdVar) {
        z6f.i(wtdVar, "channel must not be null");
    }

    @Override
    public final void c(wtd wtdVar) {
        z6f.i(wtdVar, "channel must not be null");
    }

    @Override
    public final void d(wtd wtdVar) {
        z6f.i(wtdVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && jrd.class == obj.getClass() && this.a == ((jrd) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
