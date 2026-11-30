package defpackage;
public final class abe extends uwe {
    private static final abe zzf;
    private static volatile j5f zzg;
    private int zzc;
    private long zzd;
    private long zze;

    static {
        ?? uweVar = new uwe();
        zzf = uweVar;
        uwe.g(abe.class, uweVar);
    }

    @Override
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new uwe();
            case 2:
                return new qwe(zzf);
            case 3:
                return new y5f(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001", new Object[]{"zzc", "zzd", "zze"});
            case 4:
                return zzf;
            case 5:
                j5f j5fVar2 = zzg;
                if (j5fVar2 == null) {
                    synchronized (abe.class) {
                        j5f j5fVar3 = zzg;
                        j5fVar = j5fVar3;
                        if (j5fVar3 == null) {
                            ?? obj = new Object();
                            zzg = obj;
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
