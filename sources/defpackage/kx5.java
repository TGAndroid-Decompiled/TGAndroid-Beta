package defpackage;
public final class kx5 implements v79 {
    public final Object a;

    public kx5(Object obj) {
        this.a = obj;
    }

    public static kx5 a(Object obj) {
        if (obj != null) {
            return new kx5(obj);
        }
        hed.f("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (nxd.b == null) {
            nxd.b = new Exception();
        }
        synchronized (nxd.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override
    public final Object mo8get() {
        return this.a;
    }
}
