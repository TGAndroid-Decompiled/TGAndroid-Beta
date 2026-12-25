package defpackage;
public final class jse extends sef {
    private static final jse zzd;
    private static volatile hnf zze;
    private pgf zzc = ynf.d;

    static {
        jse jseVar = new jse();
        zzd = jseVar;
        sef.g(jse.class, jseVar);
    }

    @Override
    public final Object d(int i) {
        hnf hnfVar;
        switch (ste.a[i - 1]) {
            case 1:
                return new jse();
            case 2:
                return new oef(zzd);
            case 3:
                return new wnf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", bte.class});
            case 4:
                return zzd;
            case 5:
                hnf hnfVar2 = zze;
                if (hnfVar2 == null) {
                    synchronized (jse.class) {
                        hnf hnfVar3 = zze;
                        hnfVar = hnfVar3;
                        if (hnfVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
                            hnfVar = obj;
                        }
                    }
                    return hnfVar;
                }
                return hnfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                pod.b();
                break;
        }
        return null;
    }
}
