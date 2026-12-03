package defpackage;
public final class ox4 implements e87 {
    public static final ox4 b = new ox4((byte) 0);
    public final byte a;

    public ox4(byte b2) {
        this.a = b2;
    }

    @Override
    public final e89 a(Class cls) {
        switch (this.a) {
            case 0:
                if (rx4.class.isAssignableFrom(cls)) {
                    try {
                        return (e89) rx4.d(cls.asSubclass(rx4.class)).c(3);
                    } catch (Exception e) {
                        qkc.f("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                nf6.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return rx4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
