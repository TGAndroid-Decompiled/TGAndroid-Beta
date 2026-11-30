package defpackage;
public final class sie extends jqd {
    private static volatile n0e zzbg;
    private static final sie zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        sie sieVar = new sie();
        zzbiv = sieVar;
        jqd.c(sie.class, sieVar);
    }

    public static rie j() {
        return (rie) ((hqd) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        n0e n0eVar;
        switch (dje.a[i - 1]) {
            case 1:
                return new sie();
            case 2:
                return new hqd(zzbiv);
            case 3:
                return new s1e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                n0e n0eVar2 = zzbg;
                if (n0eVar2 == null) {
                    synchronized (sie.class) {
                        n0e n0eVar3 = zzbg;
                        n0eVar = n0eVar3;
                        if (n0eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            n0eVar = obj;
                        }
                    }
                    return n0eVar;
                }
                return n0eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                m6d.a();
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
