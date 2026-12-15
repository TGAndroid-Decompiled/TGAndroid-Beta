package defpackage;
public final class ax5 implements b69, fba {
    public final Object a;

    public ax5(Object obj) {
        this.a = obj;
    }

    public static ax5 a(Object obj) {
        if (obj != null) {
            return new ax5(obj);
        }
        bbd.f("instance cannot be null");
        return null;
    }

    @Override
    public final Object mo22get() {
        return this.a;
    }
}
