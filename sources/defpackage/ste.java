package defpackage;
public final class ste extends bgf {
    private static final ste zzd;
    private static volatile qof zze;
    private yhf zzc = hpf.d;

    static {
        ste steVar = new ste();
        zzd = steVar;
        bgf.g(ste.class, steVar);
    }

    @Override
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new ste();
            case 2:
                return new xff(zzd);
            case 3:
                return new fpf(zzd, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzc", kue.class});
            case 4:
                return zzd;
            case 5:
                qof qofVar2 = zze;
                if (qofVar2 == null) {
                    synchronized (ste.class) {
                        qof qofVar3 = zze;
                        qofVar = qofVar3;
                        if (qofVar3 == null) {
                            ?? obj = new Object();
                            zze = obj;
                            qofVar = obj;
                        }
                    }
                    return qofVar;
                }
                return qofVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                uod.b();
                break;
        }
        return null;
    }
}
