package defpackage;
public final class juf implements tvf {
    public static final juf b = new juf((byte) 0);
    public final byte a;

    public juf(byte b2) {
        this.a = b2;
    }

    @Override
    public final iwf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (luf.class.isAssignableFrom(cls)) {
                    try {
                        return (iwf) luf.k(cls.asSubclass(luf.class)).h(3, null);
                    } catch (Exception e) {
                        nfc.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                gi6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return luf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
