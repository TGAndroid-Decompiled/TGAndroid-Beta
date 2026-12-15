package defpackage;
public final class trd implements ai1 {
    public final kod a;

    public trd(kod kodVar) {
        this.a = kodVar;
    }

    @Override
    public final void a(gud gudVar) {
        j7f.i(gudVar, "channel must not be null");
    }

    @Override
    public final void b(gud gudVar) {
        j7f.i(gudVar, "channel must not be null");
    }

    @Override
    public final void c(gud gudVar) {
        j7f.i(gudVar, "channel must not be null");
    }

    @Override
    public final void d(gud gudVar) {
        j7f.i(gudVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && trd.class == obj.getClass() && this.a == ((trd) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
