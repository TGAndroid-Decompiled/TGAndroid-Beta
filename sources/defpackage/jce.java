package defpackage;
public final class jce extends uye {
    private static final jce zzg;
    private static volatile k7f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        jce jceVar = new jce();
        zzg = jceVar;
        uye.g(jce.class, jceVar);
    }

    @Override
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new jce();
            case 2:
                return new qye(zzg);
            case 3:
                return new z7f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", jee.h, "zze", jee.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                k7f k7fVar2 = zzh;
                if (k7fVar2 == null) {
                    synchronized (jce.class) {
                        k7f k7fVar3 = zzh;
                        k7fVar = k7fVar3;
                        if (k7fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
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
