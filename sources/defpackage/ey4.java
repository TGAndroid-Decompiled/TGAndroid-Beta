package defpackage;
public final class ey4 implements w87 {
    public static final ey4 b = new ey4((byte) 0);
    public final byte a;

    public ey4(byte b2) {
        this.a = b2;
    }

    @Override
    public final x99 a(Class cls) {
        switch (this.a) {
            case 0:
                if (hy4.class.isAssignableFrom(cls)) {
                    try {
                        return (x99) hy4.d(cls.asSubclass(hy4.class)).c(3);
                    } catch (Exception e) {
                        lec.g("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                eg6.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return hy4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
