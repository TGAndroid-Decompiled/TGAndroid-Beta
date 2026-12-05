package defpackage;
public final class ru5 implements k39, v8a {
    public final Object a;

    public ru5(Object obj) {
        this.a = obj;
    }

    public static ru5 a(Object obj) {
        if (obj != null) {
            return new ru5(obj);
        }
        b8d.i("instance cannot be null");
        return null;
    }

    @Override
    public final Object mo4get() {
        return this.a;
    }
}
