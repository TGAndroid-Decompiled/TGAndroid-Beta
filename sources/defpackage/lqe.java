package defpackage;
public final class lqe extends dyd {
    private static volatile h8e zzbg;
    private static final lqe zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        lqe lqeVar = new lqe();
        zzbiv = lqeVar;
        dyd.c(lqe.class, lqeVar);
    }

    public static kqe j() {
        return (kqe) ((byd) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        h8e h8eVar;
        switch (wqe.a[i - 1]) {
            case 1:
                return new lqe();
            case 2:
                return new byd(zzbiv);
            case 3:
                return new m9e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                h8e h8eVar2 = zzbg;
                if (h8eVar2 == null) {
                    synchronized (lqe.class) {
                        h8e h8eVar3 = zzbg;
                        h8eVar = h8eVar3;
                        if (h8eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            h8eVar = obj;
                        }
                    }
                    return h8eVar;
                }
                return h8eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                oad.b();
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
