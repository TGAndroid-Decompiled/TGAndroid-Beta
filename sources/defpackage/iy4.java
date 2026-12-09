package defpackage;
public final class iy4 implements ba7 {
    public static final iy4 b = new iy4((byte) 0);
    public final byte a;

    public iy4(byte b2) {
        this.a = b2;
    }

    @Override
    public final cb9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (ly4.class.isAssignableFrom(cls)) {
                    try {
                        return (cb9) ly4.d(cls.asSubclass(ly4.class)).c(3);
                    } catch (Exception e) {
                        ffc.g("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                jh6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return ly4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
