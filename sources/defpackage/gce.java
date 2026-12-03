package defpackage;
public final class gce extends uye {
    private static final gce zzf;
    private static volatile k7f zzg;
    private int zzc;
    private String zzd = "";
    private String zze = "";

    static {
        gce gceVar = new gce();
        zzf = gceVar;
        uye.g(gce.class, gceVar);
    }

    public static fce k() {
        return (fce) ((qye) zzf.d(5));
    }

    @Override
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new gce();
            case 2:
                return new qye(zzf);
            case 3:
                return new z7f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                k7f k7fVar2 = zzg;
                if (k7fVar2 == null) {
                    synchronized (gce.class) {
                        k7f k7fVar3 = zzg;
                        k7fVar = k7fVar3;
                        if (k7fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
                            k7fVar = obj;
                        }
                    }
                    return k7fVar;
                }
                return k7fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                g7d.b();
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
