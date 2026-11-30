package defpackage;
public final class jae extends uwe {
    private static final jae zzd;
    private static volatile j5f zze;
    private rye zzc = a6f.d;

    static {
        jae jaeVar = new jae();
        zzd = jaeVar;
        uwe.g(jae.class, jaeVar);
    }

    @Override
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new jae();
            case 2:
                return new qwe(zzd);
            case 3:
                return new y5f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", bbe.class});
            case 4:
                return zzd;
            case 5:
                j5f j5fVar2 = zze;
                if (j5fVar2 == null) {
                    synchronized (jae.class) {
                        j5f j5fVar3 = zze;
                        j5fVar = j5fVar3;
                        if (j5fVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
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
