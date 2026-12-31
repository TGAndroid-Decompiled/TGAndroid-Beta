package defpackage;
public final class ooh extends kwg {
    private static volatile n6h zzbg;
    private static final ooh zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        ooh oohVar = new ooh();
        zzbiv = oohVar;
        kwg.c(ooh.class, oohVar);
    }

    public static noh j() {
        return (noh) ((iwg) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        n6h n6hVar;
        switch (zoh.a[i - 1]) {
            case 1:
                return new ooh();
            case 2:
                return new iwg(zzbiv);
            case 3:
                return new r7h(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                n6h n6hVar2 = zzbg;
                if (n6hVar2 == null) {
                    synchronized (ooh.class) {
                        n6h n6hVar3 = zzbg;
                        n6hVar = n6hVar3;
                        if (n6hVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            n6hVar = obj;
                        }
                    }
                    return n6hVar;
                }
                return n6hVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                scg.a();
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
