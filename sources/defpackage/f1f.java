package defpackage;
public final class f1f extends x8e {
    private static volatile bje zzbg;
    private static final f1f zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        f1f f1fVar = new f1f();
        zzbiv = f1fVar;
        x8e.c(f1f.class, f1fVar);
    }

    public static e1f j() {
        return (e1f) ((v8e) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        bje bjeVar;
        switch (q1f.a[i - 1]) {
            case 1:
                return new f1f();
            case 2:
                return new v8e(zzbiv);
            case 3:
                return new fke(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                bje bjeVar2 = zzbg;
                if (bjeVar2 == null) {
                    synchronized (f1f.class) {
                        bje bjeVar3 = zzbg;
                        bjeVar = bjeVar3;
                        if (bjeVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            bjeVar = obj;
                        }
                    }
                    return bjeVar;
                }
                return bjeVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hpd.a();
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
