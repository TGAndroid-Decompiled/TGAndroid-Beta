package defpackage;
public final class boe extends uvd {
    private static volatile y5e zzbg;
    private static final boe zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        boe boeVar = new boe();
        zzbiv = boeVar;
        uvd.c(boe.class, boeVar);
    }

    public static aoe j() {
        return (aoe) ((svd) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        y5e y5eVar;
        switch (moe.a[i - 1]) {
            case 1:
                return new boe();
            case 2:
                return new svd(zzbiv);
            case 3:
                return new d7e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                y5e y5eVar2 = zzbg;
                if (y5eVar2 == null) {
                    synchronized (boe.class) {
                        y5e y5eVar3 = zzbg;
                        y5eVar = y5eVar3;
                        if (y5eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            y5eVar = obj;
                        }
                    }
                    return y5eVar;
                }
                return y5eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                b8d.b();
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
