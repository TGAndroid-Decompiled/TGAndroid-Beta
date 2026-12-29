package defpackage;
public final class nki implements xli {
    public static final nki b = new nki((byte) 0);
    public final byte a;

    public nki(byte b2) {
        this.a = b2;
    }

    @Override
    public final mmi zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (pki.class.isAssignableFrom(cls)) {
                    try {
                        return (mmi) pki.k(cls.asSubclass(pki.class)).h(3, null);
                    } catch (Exception e) {
                        cze.g("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                ej6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return pki.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
