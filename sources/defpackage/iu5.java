package defpackage;
public final class iu5 implements c29, o7a {
    public final Object a;

    public iu5(Object obj) {
        this.a = obj;
    }

    public static iu5 a(Object obj) {
        if (obj != null) {
            return new iu5(obj);
        }
        g7d.j("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (upd.b == null) {
            upd.b = new Exception();
        }
        synchronized (upd.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override
    public final Object mo11get() {
        return this.a;
    }
}
