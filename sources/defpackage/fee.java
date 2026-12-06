package defpackage;
public final class fee extends p0f {
    private static final fee zzd;
    private static volatile f9f zze;
    private m2f zzc = w9f.d;

    static {
        fee feeVar = new fee();
        zzd = feeVar;
        p0f.g(fee.class, feeVar);
    }

    @Override
    public final Object d(int i) {
        f9f f9fVar;
        switch (ofe.a[i - 1]) {
            case 1:
                return new fee();
            case 2:
                return new l0f(zzd);
            case 3:
                return new u9f(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", xee.class});
            case 4:
                return zzd;
            case 5:
                f9f f9fVar2 = zze;
                if (f9fVar2 == null) {
                    synchronized (fee.class) {
                        f9f f9fVar3 = zze;
                        f9fVar = f9fVar3;
                        if (f9fVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
                            f9fVar = obj;
                        }
                    }
                    return f9fVar;
                }
                return f9fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i8d.b();
                break;
        }
        return null;
    }
}
