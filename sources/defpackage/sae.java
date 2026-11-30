package defpackage;
public final class sae extends uwe {
    private static final sae zzj;
    private static volatile j5f zzk;
    private int zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private float zzi;

    static {
        ?? uweVar = new uwe();
        zzj = uweVar;
        uwe.g(sae.class, uweVar);
    }

    @Override
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new uwe();
            case 2:
                return new qwe(zzj);
            case 3:
                return new y5f(zzj, "\u0001\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဌ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ခ\u0005", new Object[]{"zzc", "zzd", ice.f, "zze", ice.e, "zzf", ice.d, "zzg", "zzh", "zzi"});
            case 4:
                return zzj;
            case 5:
                j5f j5fVar2 = zzk;
                if (j5fVar2 == null) {
                    synchronized (sae.class) {
                        j5f j5fVar3 = zzk;
                        j5fVar = j5fVar3;
                        if (j5fVar3 == null) {
                            ?? obj = new Object();
                            zzk = obj;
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
