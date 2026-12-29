package defpackage;
public final class v7h extends ith {
    private static final v7h zzi;
    private static volatile x1i zzj;
    private int zzc;
    private c7h zzd;
    private q7h zze;
    private m7h zzf;
    private int zzg;
    private boolean zzh;

    static {
        ?? ithVar = new ith();
        zzi = ithVar;
        ith.g(v7h.class, ithVar);
    }

    public static u7h k() {
        return (u7h) ((eth) zzi.d(5));
    }

    @Override
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new ith();
            case 2:
                return new eth(zzi);
            case 3:
                return new n2i(zzi, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004င\u0003\u0005ဇ\u0004", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh"});
            case 4:
                return zzi;
            case 5:
                x1i x1iVar2 = zzj;
                if (x1iVar2 == null) {
                    synchronized (v7h.class) {
                        x1i x1iVar3 = zzj;
                        x1iVar = x1iVar3;
                        if (x1iVar3 == null) {
                            ?? obj = new Object();
                            zzj = obj;
                            x1iVar = obj;
                        }
                    }
                    return x1iVar;
                }
                return x1iVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i3g.b();
                break;
        }
        return null;
    }

    public final void j(m7h m7hVar) {
        this.zzf = m7hVar;
        this.zzc |= 4;
    }
}
