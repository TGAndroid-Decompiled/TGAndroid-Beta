package defpackage;
public final class nee extends a1f {
    private static final nee zzf;
    private static volatile q9f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        nee neeVar = new nee();
        zzf = neeVar;
        a1f.g(nee.class, neeVar);
    }

    public static mee k() {
        return (mee) ((w0f) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        q9f q9fVar;
        switch (age.a[i - 1]) {
            case 1:
                return new nee();
            case 2:
                return new w0f(zzf);
            case 3:
                return new faf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                q9f q9fVar2 = zzg;
                if (q9fVar2 == null) {
                    synchronized (nee.class) {
                        q9f q9fVar3 = zzg;
                        q9fVar = q9fVar3;
                        if (q9fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            q9fVar = obj;
                        }
                    }
                    return q9fVar;
                }
                return q9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                t8d.b();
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
