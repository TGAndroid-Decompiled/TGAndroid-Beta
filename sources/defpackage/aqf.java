package defpackage;
public final class aqf implements krf {
    public static final aqf b = new aqf((byte) 0);
    public final byte a;

    public aqf(byte b2) {
        this.a = b2;
    }

    @Override
    public final zrf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (cqf.class.isAssignableFrom(cls)) {
                    try {
                        return (zrf) cqf.k(cls.asSubclass(cqf.class)).h(3, null);
                    } catch (Exception e) {
                        qkc.f("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                nf6.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return cqf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
