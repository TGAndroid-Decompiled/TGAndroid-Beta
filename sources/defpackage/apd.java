package defpackage;
public final class apd implements ph1 {
    public final rld a;

    public apd(rld rldVar) {
        this.a = rldVar;
    }

    @Override
    public final void a(ord ordVar) {
        n4f.i(ordVar, "channel must not be null");
    }

    @Override
    public final void b(ord ordVar) {
        n4f.i(ordVar, "channel must not be null");
    }

    @Override
    public final void c(ord ordVar) {
        n4f.i(ordVar, "channel must not be null");
    }

    @Override
    public final void d(ord ordVar) {
        n4f.i(ordVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && apd.class == obj.getClass() && this.a == ((apd) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
