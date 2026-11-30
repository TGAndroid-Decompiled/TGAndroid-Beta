package defpackage;
public final class iae extends uwe {
    private static final iae zzg;
    private static volatile j5f zzh;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        iae iaeVar = new iae();
        zzg = iaeVar;
        uwe.g(iae.class, iaeVar);
    }

    @Override
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new iae();
            case 2:
                return new qwe(zzg);
            case 3:
                return new y5f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဈ\u0002", new Object[]{"zzc", "zzd", ice.h, "zze", ice.i, "zzf"});
            case 4:
                return zzg;
            case 5:
                j5f j5fVar2 = zzh;
                if (j5fVar2 == null) {
                    synchronized (iae.class) {
                        j5f j5fVar3 = zzh;
                        j5fVar = j5fVar3;
                        if (j5fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
                            j5fVar = obj;
                        }
                    }
                    return j5fVar;
                }
                return j5fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                p4d.b();
                break;
        }
        return null;
    }
}
