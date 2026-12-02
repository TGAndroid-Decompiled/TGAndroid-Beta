package defpackage;
public final class ju5 implements d29, p7a {
    public final Object a;

    public ju5(Object obj) {
        this.a = obj;
    }

    public static ju5 a(Object obj) {
        if (obj != null) {
            return new ju5(obj);
        }
        h7d.j("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (vpd.b == null) {
            vpd.b = new Exception();
        }
        synchronized (vpd.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override
    public final Object mo11get() {
        return this.a;
    }
}
