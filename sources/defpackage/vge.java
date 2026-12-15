package defpackage;
public final class vge extends f3f {
    private static final vge zzd;
    private static volatile vbf zze;
    private c5f zzc = mcf.d;

    static {
        vge vgeVar = new vge();
        zzd = vgeVar;
        f3f.g(vge.class, vgeVar);
    }

    @Override
    public final Object d(int i) {
        vbf vbfVar;
        switch (eie.a[i - 1]) {
            case 1:
                return new vge();
            case 2:
                return new b3f(zzd);
            case 3:
                return new kcf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", nhe.class});
            case 4:
                return zzd;
            case 5:
                vbf vbfVar2 = zze;
                if (vbfVar2 == null) {
                    synchronized (vge.class) {
                        vbf vbfVar3 = zze;
                        vbfVar = vbfVar3;
                        if (vbfVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
                            vbfVar = obj;
                        }
                    }
                    return vbfVar;
                }
                return vbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                zad.b();
                break;
        }
        return null;
    }
}
