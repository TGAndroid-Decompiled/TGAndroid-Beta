package defpackage;
public final class mce extends uye {
    private static final mce zzl;
    private static volatile k7f zzm;
    private int zzc;
    private boolean zze;
    private int zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private boolean zzk;
    private String zzd = "";
    private String zzj = "";

    static {
        mce mceVar = new mce();
        zzl = mceVar;
        uye.g(mce.class, mceVar);
    }

    @Override
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new mce();
            case 2:
                return new qye(zzl);
            case 3:
                return new z7f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0003ဌ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဈ\u0006\bဇ\u0007", new Object[]{"zzc", "zzd", "zze", "zzf", jee.b, "zzg", "zzh", "zzi", "zzj", "zzk"});
            case 4:
                return zzl;
            case 5:
                k7f k7fVar2 = zzm;
                if (k7fVar2 == null) {
                    synchronized (mce.class) {
                        k7f k7fVar3 = zzm;
                        k7fVar = k7fVar3;
                        if (k7fVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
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
                h7d.b();
                break;
        }
        return null;
    }
}
