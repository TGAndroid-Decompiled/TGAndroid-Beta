package defpackage;
public final class qx4 implements g87 {
    public static final qx4 b = new qx4((byte) 0);
    public final byte a;

    public qx4(byte b2) {
        this.a = b2;
    }

    @Override
    public final f89 a(Class cls) {
        switch (this.a) {
            case 0:
                if (tx4.class.isAssignableFrom(cls)) {
                    try {
                        return (f89) tx4.d(cls.asSubclass(tx4.class)).c(3);
                    } catch (Exception e) {
                        rkc.f("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                pf6.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return tx4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
