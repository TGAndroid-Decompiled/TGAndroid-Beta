package defpackage;
public final class apf implements kqf {
    public static final apf b = new apf((byte) 0);
    public final byte a;

    public apf(byte b2) {
        this.a = b2;
    }

    @Override
    public final zqf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (cpf.class.isAssignableFrom(cls)) {
                    try {
                        return (zqf) cpf.k(cls.asSubclass(cpf.class)).h(3, null);
                    } catch (Exception e) {
                        kic.g("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                ue6.j("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return cpf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
