package defpackage;
public final class prf implements zsf {
    public static final prf b = new prf((byte) 0);
    public final byte a;

    public prf(byte b2) {
        this.a = b2;
    }

    @Override
    public final otf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (rrf.class.isAssignableFrom(cls)) {
                    try {
                        return (otf) rrf.k(cls.asSubclass(rrf.class)).h(3, null);
                    } catch (Exception e) {
                        ucc.g("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                zf6.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return rrf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
