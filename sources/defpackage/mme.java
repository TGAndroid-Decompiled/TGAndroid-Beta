package defpackage;
public final class mme extends eud {
    private static volatile i4e zzbg;
    private static final mme zzbiv;
    private int zzbb;
    private String zzbis = "";
    private long zzbit;
    private long zzbiu;
    private int zzya;

    static {
        mme mmeVar = new mme();
        zzbiv = mmeVar;
        eud.c(mme.class, mmeVar);
    }

    public static lme j() {
        return (lme) ((cud) zzbiv.a(5));
    }

    @Override
    public final Object a(int i) {
        i4e i4eVar;
        switch (xme.a[i - 1]) {
            case 1:
                return new mme();
            case 2:
                return new cud(zzbiv);
            case 3:
                return new n5e(zzbiv, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0005\u0000\u0000\u0000\u0001\u0004\u0000\u0002\b\u0001\u0003\u0002\u0002\u0004\u0002\u0003", new Object[]{"zzbb", "zzya", "zzbis", "zzbit", "zzbiu"});
            case 4:
                return zzbiv;
            case 5:
                i4e i4eVar2 = zzbg;
                if (i4eVar2 == null) {
                    synchronized (mme.class) {
                        i4e i4eVar3 = zzbg;
                        i4eVar = i4eVar3;
                        if (i4eVar3 == null) {
                            ?? obj = new Object();
                            zzbg = obj;
                            i4eVar = obj;
                        }
                    }
                    return i4eVar;
                }
                return i4eVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                h7d.b();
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
