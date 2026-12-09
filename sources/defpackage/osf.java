package defpackage;
public final class osf implements ytf {
    public static final osf b = new osf((byte) 0);
    public final byte a;

    public osf(byte b2) {
        this.a = b2;
    }

    @Override
    public final nuf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (qsf.class.isAssignableFrom(cls)) {
                    try {
                        return (nuf) qsf.k(cls.asSubclass(qsf.class)).h(3, null);
                    } catch (Exception e) {
                        ffc.g("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                jh6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return qsf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
