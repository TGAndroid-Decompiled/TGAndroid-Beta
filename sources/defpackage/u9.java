package defpackage;
public final class u9 implements t39, h9a {
    public final Object a;

    public u9(Object obj) {
        this.a = obj;
    }

    public static u9 a(Object obj) {
        if (obj != null) {
            return new u9(obj);
        }
        i8d.i("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (prd.b == null) {
            prd.b = new Exception();
        }
        synchronized (prd.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override
    public final Object mo0get() {
        return this.a;
    }
}
