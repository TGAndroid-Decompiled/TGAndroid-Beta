package defpackage;
public final class nue extends bgf {
    private static final nue zzi;
    private static volatile qof zzj;
    private int zzc;
    private ute zzd;
    private iue zze;
    private eue zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? bgfVar = new bgf();
        zzi = bgfVar;
        bgf.g(nue.class, bgfVar);
    }

    public static mue k() {
        return (mue) ((xff) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        qof qofVar;
        switch (bve.a[i - 1]) {
            case 1:
                return new bgf();
            case 2:
                return new xff(zzi);
            case 3:
                return new fpf(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                qof qofVar2 = zzj;
                if (qofVar2 == null) {
                    synchronized (nue.class) {
                        qof qofVar3 = zzj;
                        qofVar = qofVar3;
                        if (qofVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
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

    public final void j(eue eueVar) {
        this.zzf = eueVar;
        this.zzc |= 4;
    }
}
