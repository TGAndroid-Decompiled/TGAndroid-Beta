package defpackage;
public final class bqf implements lrf {
    public static final bqf b = new bqf((byte) 0);
    public final byte a;

    public bqf(byte b2) {
        this.a = b2;
    }

    @Override
    public final asf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (dqf.class.isAssignableFrom(cls)) {
                    try {
                        return (asf) dqf.k(cls.asSubclass(dqf.class)).h(3, null);
                    } catch (Exception e) {
                        rkc.f("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                of6.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return dqf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
