package defpackage;
public final class uw4 implements l77 {
    public static final uw4 b = new uw4((byte) 0);
    public final byte a;

    public uw4(byte b2) {
        this.a = b2;
    }

    @Override
    public final n79 a(Class cls) {
        switch (this.a) {
            case 0:
                if (xw4.class.isAssignableFrom(cls)) {
                    try {
                        return (n79) xw4.d(cls.asSubclass(xw4.class)).c(3);
                    } catch (Exception e) {
                        nic.g("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                te6.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return xw4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
