package defpackage;
public final class t4g implements d6g {
    public static final t4g b = new t4g((byte) 0);
    public final byte a;

    public t4g(byte b2) {
        this.a = b2;
    }

    @Override
    public final s6g zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (v4g.class.isAssignableFrom(cls)) {
                    try {
                        return (s6g) v4g.k(cls.asSubclass(v4g.class)).h(3, null);
                    } catch (Exception e) {
                        nhc.k("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                nn6.k("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return v4g.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
