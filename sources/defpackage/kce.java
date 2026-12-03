package defpackage;
public final class kce extends uye {
    private static final kce zzd;
    private static volatile k7f zze;
    private r0f zzc = b8f.d;

    static {
        kce kceVar = new kce();
        zzd = kceVar;
        uye.g(kce.class, kceVar);
    }

    @Override
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new kce();
            case 2:
                return new qye(zzd);
            case 3:
                return new z7f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", cde.class});
            case 4:
                return zzd;
            case 5:
                k7f k7fVar2 = zze;
                if (k7fVar2 == null) {
                    synchronized (kce.class) {
                        k7f k7fVar3 = zze;
                        k7fVar = k7fVar3;
                        if (k7fVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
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
