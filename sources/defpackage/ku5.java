package defpackage;
public final class ku5 implements d29, p7a {
    public final Object a;

    public ku5(Object obj) {
        this.a = obj;
    }

    public static ku5 a(Object obj) {
        if (obj != null) {
            return new ku5(obj);
        }
        h7d.j("instance cannot be null");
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
