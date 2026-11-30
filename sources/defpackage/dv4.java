package defpackage;
public final class dv4 implements k57 {
    public static final dv4 b = new dv4((byte) 0);
    public final byte a;

    public dv4(byte b2) {
        this.a = b2;
    }

    @Override
    public final d59 a(Class cls) {
        switch (this.a) {
            case 0:
                if (gv4.class.isAssignableFrom(cls)) {
                    try {
                        return (d59) gv4.d(cls.asSubclass(gv4.class)).c(3);
                    } catch (Exception e) {
                        wtb.j("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                kr5.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean b(Class cls) {
        switch (this.a) {
            case 0:
                return gv4.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
