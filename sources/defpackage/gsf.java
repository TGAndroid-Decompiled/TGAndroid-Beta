package defpackage;
public final class gsf implements qtf {
    public static final gsf b = new gsf((byte) 0);
    public final byte a;

    public gsf(byte b2) {
        this.a = b2;
    }

    @Override
    public final fuf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (isf.class.isAssignableFrom(cls)) {
                    try {
                        return (fuf) isf.k(cls.asSubclass(isf.class)).h(3, null);
                    } catch (Exception e) {
                        odc.g("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                ih6.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return isf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
