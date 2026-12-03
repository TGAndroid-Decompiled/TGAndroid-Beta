package defpackage;
public final class bud implements x1e {
    public static final bud b = new bud((byte) 0);
    public final byte a;

    public bud(byte b2) {
        this.a = b2;
    }

    @Override
    public final boolean zza(Class cls) {
        switch (this.a) {
            case 0:
                return eud.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }

    @Override
    public final n5e zzb(Class cls) {
        String str;
        String str2;
        switch (this.a) {
            case 0:
                if (!eud.class.isAssignableFrom(cls)) {
                    String name = cls.getName();
                    if (name.length() != 0) {
                        str2 = "Unsupported message type: ".concat(name);
                    } else {
                        str2 = new String("Unsupported message type: ");
                    }
                    throw new IllegalArgumentException(str2);
                }
                try {
                    return (n5e) eud.d(cls.asSubclass(eud.class)).a(3);
                } catch (Exception e) {
                    String name2 = cls.getName();
                    if (name2.length() != 0) {
                        str = "Unable to get message info for ".concat(name2);
                    } else {
                        str = new String("Unable to get message info for ");
                    }
                    throw new RuntimeException(str, e);
                }
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }
}
