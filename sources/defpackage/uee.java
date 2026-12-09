package defpackage;
public final class uee extends j1f {
    private static final uee zzf;
    private static volatile z9f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        uee ueeVar = new uee();
        zzf = ueeVar;
        j1f.g(uee.class, ueeVar);
    }

    public static tee k() {
        return (tee) ((f1f) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        z9f z9fVar;
        switch (hge.a[i - 1]) {
            case 1:
                return new uee();
            case 2:
                return new f1f(zzf);
            case 3:
                return new oaf(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                z9f z9fVar2 = zzg;
                if (z9fVar2 == null) {
                    synchronized (uee.class) {
                        z9f z9fVar3 = zzg;
                        z9fVar = z9fVar3;
                        if (z9fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            z9fVar = obj;
                        }
                    }
                    return z9fVar;
                }
                return z9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                c9d.b();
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
