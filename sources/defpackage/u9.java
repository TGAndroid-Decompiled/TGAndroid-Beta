package defpackage;
public final class u9 implements t49, u9a {
    public final Object a;

    public u9(Object obj) {
        this.a = obj;
    }

    public static u9 a(Object obj) {
        if (obj != null) {
            return new u9(obj);
        }
        t8d.i("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (bsd.b == null) {
            bsd.b = new Exception();
        }
        synchronized (bsd.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override
    public final Object mo8get() {
        return this.a;
    }
}
