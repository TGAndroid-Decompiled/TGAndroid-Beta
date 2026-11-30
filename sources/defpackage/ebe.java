package defpackage;
public final class ebe extends uwe {
    private static final ebe zzi;
    private static volatile j5f zzj;
    private int zzc;
    private lae zzd;
    private zae zze;
    private vae zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? uweVar = new uwe();
        zzi = uweVar;
        uwe.g(ebe.class, uweVar);
    }

    public static dbe k() {
        return (dbe) ((qwe) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new uwe();
            case 2:
                return new qwe(zzi);
            case 3:
                return new y5f(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                j5f j5fVar2 = zzj;
                if (j5fVar2 == null) {
                    synchronized (ebe.class) {
                        j5f j5fVar3 = zzj;
                        j5fVar = j5fVar3;
                        if (j5fVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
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

    public final void j(vae vaeVar) {
        this.zzf = vaeVar;
        this.zzc |= 4;
    }
}
