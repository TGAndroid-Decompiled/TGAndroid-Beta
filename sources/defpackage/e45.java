package defpackage;
public final class e45 implements rh7 {
    public static final e45 b = new e45((byte) 0);
    public final byte a;

    public e45(byte b2) {
        this.a = b2;
    }

    @Override
    public final rk9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (h45.class.isAssignableFrom(cls)) {
                    try {
                        return (rk9) h45.d(cls.asSubclass(h45.class)).c(3);
                    } catch (Exception e) {
                        w5c.i("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                wo6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return h45.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
