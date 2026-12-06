package defpackage;
public final class vrf implements ftf {
    public static final vrf b = new vrf((byte) 0);
    public final byte a;

    public vrf(byte b2) {
        this.a = b2;
    }

    @Override
    public final utf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (xrf.class.isAssignableFrom(cls)) {
                    try {
                        return (utf) xrf.k(cls.asSubclass(xrf.class)).h(3, null);
                    } catch (Exception e) {
                        lec.g("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                eg6.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return xrf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
