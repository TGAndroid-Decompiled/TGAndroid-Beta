package defpackage;
public final class bw5 implements e59, caa {
    public final Object a;

    public bw5(Object obj) {
        this.a = obj;
    }

    public static bw5 a(Object obj) {
        if (obj != null) {
            return new bw5(obj);
        }
        c9d.i("instance cannot be null");
        return null;
    }

    public final Object b() {
        if (hsd.b == null) {
            hsd.b = new Exception();
        }
        synchronized (hsd.a) {
        }
        throw new IllegalStateException("Must call PhenotypeContext.setContext() first");
    }

    @Override
    public final Object mo9get() {
        return this.a;
    }
}
