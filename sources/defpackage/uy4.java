package defpackage;
public final class uy4 implements ja7 {
    public static final uy4 b = new uy4((byte) 0);
    public final byte a;

    public uy4(byte b2) {
        this.a = b2;
    }

    @Override
    public final ub9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (xy4.class.isAssignableFrom(cls)) {
                    try {
                        return (ub9) xy4.d(cls.asSubclass(xy4.class)).c(3);
                    } catch (Exception e) {
                        gfc.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                ei6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return xy4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
