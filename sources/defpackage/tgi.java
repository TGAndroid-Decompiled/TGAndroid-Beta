package defpackage;
public final class tgi implements dii {
    public static final tgi b = new tgi((byte) 0);
    public final byte a;

    public tgi(byte b2) {
        this.a = b2;
    }

    @Override
    public final sii zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (vgi.class.isAssignableFrom(cls)) {
                    try {
                        return (sii) vgi.k(cls.asSubclass(vgi.class)).h(3, null);
                    } catch (Exception e) {
                        wte.i("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                ji6.l("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return vgi.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
