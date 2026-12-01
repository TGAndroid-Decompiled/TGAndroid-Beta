package defpackage;
public final class bpf implements lqf {
    public static final bpf b = new bpf((byte) 0);
    public final byte a;

    public bpf(byte b2) {
        this.a = b2;
    }

    @Override
    public final arf zzb(Class cls) {
        switch (this.a) {
            case 0:
                if (dpf.class.isAssignableFrom(cls)) {
                    try {
                        return (arf) dpf.k(cls.asSubclass(dpf.class)).h(3, null);
                    } catch (Exception e) {
                        nic.g("Unable to get message info for ".concat(cls.getName()), e);
                        return null;
                    }
                }
                te6.i("Unsupported message type: ".concat(cls.getName()));
                return null;
            default:
                throw new IllegalStateException("This should never be called.");
        }
    }

    @Override
    public final boolean zzc(Class cls) {
        switch (this.a) {
            case 0:
                return dpf.class.isAssignableFrom(cls);
            default:
                return false;
        }
    }
}
