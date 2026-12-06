package defpackage;
public final class bee extends p0f {
    private static final bee zzf;
    private static volatile f9f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        bee beeVar = new bee();
        zzf = beeVar;
        p0f.g(bee.class, beeVar);
    }

    public static aee k() {
        return (aee) ((l0f) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new bee();
            case 2:
                return new l0f(zzf);
            case 3:
                return new u9f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                f9f f9fVar2 = zzg;
                if (f9fVar2 == null) {
                    synchronized (bee.class) {
                        f9f f9fVar3 = zzg;
                        f9fVar = f9fVar3;
                        if (f9fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            f9fVar = obj;
                        }
                    }
                    return f9fVar;
                }
                return f9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i8d.b();
                break;
        }
        return null;
    }

    public final void j(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void m(String str) {
        this.zzc |= 2;
        this.zze = str;
    }
}
