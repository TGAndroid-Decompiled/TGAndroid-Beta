package defpackage;
public final class nuf implements xvf {
    public static final nuf b = new nuf((byte) 0);
    public final byte a;

    public nuf(byte b2) {
        this.a = b2;
    }

    @Override
    public final mwf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (puf.class.isAssignableFrom(cls)) {
                    try {
                        return (mwf) puf.k(cls.asSubclass(puf.class)).h(3, null);
                    } catch (Exception e) {
                        rfc.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                ji6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return puf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
