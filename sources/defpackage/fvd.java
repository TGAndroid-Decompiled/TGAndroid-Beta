package defpackage;
public final class fvd implements xh1 {
    public final wrd a;

    public fvd(wrd wrdVar) {
        this.a = wrdVar;
    }

    @Override
    public final void a(txd txdVar) {
        saf.i(txdVar, "channel must not be null");
    }

    @Override
    public final void b(txd txdVar) {
        saf.i(txdVar, "channel must not be null");
    }

    @Override
    public final void c(txd txdVar) {
        saf.i(txdVar, "channel must not be null");
    }

    @Override
    public final void d(txd txdVar) {
        saf.i(txdVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && fvd.class == obj.getClass() && this.a == ((fvd) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
