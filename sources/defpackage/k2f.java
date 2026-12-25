package defpackage;
public final class k2f extends eae {
    private static volatile ike zzbg;
    private static final k2f zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        k2f k2fVar = new k2f();
        zzbiv = k2fVar;
        eae.c(k2f.class, k2fVar);
    }

    public static j2f j() {
        return (j2f) ((cae) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        ike ikeVar;
        switch (v2f.a[i - 1]) {
            case 1:
                return new k2f();
            case 2:
                return new cae(zzbiv);
            case 3:
                return new nle(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                ike ikeVar2 = zzbg;
                if (ikeVar2 == null) {
                    synchronized (k2f.class) {
                        ike ikeVar3 = zzbg;
                        ikeVar = ikeVar3;
                        if (ikeVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            ikeVar = obj;
                        }
                    }
                    return ikeVar;
                }
                return ikeVar2;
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
