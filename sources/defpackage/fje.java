package defpackage;
public final class fje extends vqd {
    private static volatile a1e zzbg;
    private static final fje zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        fje fjeVar = new fje();
        zzbiv = fjeVar;
        vqd.c(fje.class, fjeVar);
    }

    public static eje j() {
        return (eje) ((tqd) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        a1e a1eVar;
        switch (qje.a[i - 1]) {
            case 1:
                return new fje();
            case 2:
                return new tqd(zzbiv);
            case 3:
                return new f2e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                a1e a1eVar2 = zzbg;
                if (a1eVar2 == null) {
                    synchronized (fje.class) {
                        a1e a1eVar3 = zzbg;
                        a1eVar = a1eVar3;
                        if (a1eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            a1eVar = obj;
                        }
                    }
                    return a1eVar;
                }
                return a1eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                w3d.b();
                break;
        }
        return null;
    }

    public final int e() {
        return this.zzya;
    }

    public final boolean f() {
        if ((this.zzbb & 1) == 1) {
            return true;
        }
        return false;
    }

    public final String g() {
        return this.zzbis;
    }

    public final long h() {
        return this.zzbit;
    }

    public final long i() {
        return this.zzbiu;
    }

    public final void k(String str) {
        this.zzbb |= 2;
        this.zzbis = str;
    }

    public final void l(long j) {
        this.zzbb |= 4;
        this.zzbit = j;
    }

    public final void m(long j) {
        this.zzbb |= 8;
        this.zzbiu = j;
    }
}
