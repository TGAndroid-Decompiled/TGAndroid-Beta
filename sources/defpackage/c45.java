package defpackage;
public final class c45 implements ch7 {
    public static final c45 b = new c45((byte) 0);
    public final byte a;

    public c45(byte b2) {
        this.a = b2;
    }

    @Override
    public final qj9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (f45.class.isAssignableFrom(cls)) {
                    try {
                        return (qj9) f45.d(cls.asSubclass(f45.class)).c(3);
                    } catch (Exception e) {
                        qac.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                to6.k("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return f45.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
