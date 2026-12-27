package defpackage;
public final class mqh implements wrh {
    public static final mqh b = new mqh((byte) 0);
    public final byte a;

    public mqh(byte b2) {
        this.a = b2;
    }

    @Override
    public final lsh zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (oqh.class.isAssignableFrom(cls)) {
                    try {
                        return (lsh) oqh.k(cls.asSubclass(oqh.class)).h(3, null);
                    } catch (Exception e) {
                        zwd.h("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                po6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return oqh.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
