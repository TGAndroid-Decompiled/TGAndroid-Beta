package defpackage;
public final class ahh extends vog {
    private static volatile zyg zzbg;
    private static final ahh zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        ahh ahhVar = new ahh();
        zzbiv = ahhVar;
        vog.c(ahh.class, ahhVar);
    }

    public static zgh j() {
        return (zgh) ((tog) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        zyg zygVar;
        switch (lhh.a[i - 1]) {
            case 1:
                return new ahh();
            case 2:
                return new tog(zzbiv);
            case 3:
                return new d0h(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                zyg zygVar2 = zzbg;
                if (zygVar2 == null) {
                    synchronized (ahh.class) {
                        zyg zygVar3 = zzbg;
                        zygVar = zygVar3;
                        if (zygVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            zygVar = obj;
                        }
                    }
                    return zygVar;
                }
                return zygVar2;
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
