package defpackage;
public final class gy4 implements o97 {
    public static final gy4 b = new gy4((byte) 0);
    public final byte a;

    public gy4(byte b2) {
        this.a = b2;
    }

    @Override
    public final ta9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (jy4.class.isAssignableFrom(cls)) {
                    try {
                        return (ta9) jy4.d(cls.asSubclass(jy4.class)).c(3);
                    } catch (Exception e) {
                        odc.g("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                ih6.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return jy4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
