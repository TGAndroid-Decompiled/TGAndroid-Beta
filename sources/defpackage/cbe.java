package defpackage;
public final class cbe extends uwe {
    private static final cbe zzh;
    private static volatile j5f zzi;
    private int zzc;
    private jae zzd;
    private int zze;
    private tae zzf;
    private iae zzg;

    static {
        ?? uweVar = new uwe();
        zzh = uweVar;
        uwe.g(cbe.class, uweVar);
    }

    @Override
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new uwe();
            case 2:
                return new qwe(zzh);
            case 3:
                return new y5f(zzh, "\u0001\u0004\u0000\u0001\u0001\u0011\u0004\u0000\u0000\u0000\u0001ဉ\u0000\u0002င\u0001\u0010ဉ\u0002\u0011ဉ\u0003", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg"});
            case 4:
                return zzh;
            case 5:
                j5f j5fVar2 = zzi;
                if (j5fVar2 == null) {
                    synchronized (cbe.class) {
                        j5f j5fVar3 = zzi;
                        j5fVar = j5fVar3;
                        if (j5fVar3 == null) {
                            ?? obj = new Object();
                            zzi = obj;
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
