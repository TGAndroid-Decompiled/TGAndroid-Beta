package defpackage;
public final class dz4 implements rb7 {
    public static final dz4 b = new dz4((byte) 0);
    public final byte a;

    public dz4(byte b2) {
        this.a = b2;
    }

    @Override
    public final wd9 a(Class cls) {
        switch (this.a) {
            case 0:
                if (gz4.class.isAssignableFrom(cls)) {
                    try {
                        return (wd9) gz4.d(cls.asSubclass(gz4.class)).c(3);
                    } catch (Exception e) {
                        xhc.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                vi6.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return gz4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
