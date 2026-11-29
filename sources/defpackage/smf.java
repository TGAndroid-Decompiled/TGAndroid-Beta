package defpackage;
public final class smf implements cof {
    public static final smf b = new smf((byte) 0);
    public final byte a;

    public smf(byte b2) {
        this.a = b2;
    }

    @Override
    public final rof zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (umf.class.isAssignableFrom(cls)) {
                    try {
                        return (rof) umf.k(cls.asSubclass(umf.class)).h(3, null);
                    } catch (Exception e) {
                        okb.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                no5.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return umf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
