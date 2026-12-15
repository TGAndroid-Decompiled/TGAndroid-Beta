package defpackage;
public final class luf implements vvf {
    public static final luf b = new luf((byte) 0);
    public final byte a;

    public luf(byte b2) {
        this.a = b2;
    }

    @Override
    public final kwf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (nuf.class.isAssignableFrom(cls)) {
                    try {
                        return (kwf) nuf.k(cls.asSubclass(nuf.class)).h(3, null);
                    } catch (Exception e) {
                        pfc.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                hi6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return nuf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
