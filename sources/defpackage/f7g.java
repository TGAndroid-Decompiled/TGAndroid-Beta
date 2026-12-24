package defpackage;
public final class f7g implements p8g {
    public static final f7g b = new f7g((byte) 0);
    public final byte a;

    public f7g(byte b2) {
        this.a = b2;
    }

    @Override
    public final e9g zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (h7g.class.isAssignableFrom(cls)) {
                    try {
                        return (e9g) h7g.k(cls.asSubclass(h7g.class)).h(3, null);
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
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return h7g.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
