package defpackage;
public final class gmf implements qnf {
    public static final gmf b = new gmf((byte) 0);
    public final byte a;

    public gmf(byte b2) {
        this.a = b2;
    }

    @Override
    public final fof zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (imf.class.isAssignableFrom(cls)) {
                    try {
                        return (fof) imf.k(cls.asSubclass(imf.class)).h(3, null);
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
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return imf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
