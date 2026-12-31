package defpackage;
public final class v9 implements v19, z5a {
    public final Object a;

    public v9(Object obj) {
        this.a = obj;
    }

    public static v9 a(Object obj) {
        if (obj != null) {
            return new v9(obj);
        }
        scg.i("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (fsg.b == null) {
            fsg.b = new Exception();
        }
        synchronized (fsg.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override
    public final Object mo4get() {
        return this.a;
    }
}
