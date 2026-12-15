package defpackage;
public final class cjf extends luf {
    private static final cjf zzb;
    private int zzd;
    private xlf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private jpf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? lufVar = new luf();
        zzb = lufVar;
        luf.e(cjf.class, lufVar);
    }

    public static bjf l() {
        return (bjf) zzb.j();
    }

    public static bjf m(cjf cjfVar) {
        kuf j = zzb.j();
        luf lufVar = j.a;
        if (!lufVar.equals(cjfVar)) {
            if (!j.b.g()) {
                luf lufVar2 = (luf) lufVar.h(4, null);
                gwf.c.a(lufVar2.getClass()).c(lufVar2, j.b);
                j.b = lufVar2;
            }
            luf lufVar3 = j.b;
            gwf.c.a(lufVar3.getClass()).c(lufVar3, cjfVar);
        }
        return (bjf) j;
    }

    public static cjf n() {
        return zzb;
    }

    public static void o(cjf cjfVar, xlf xlfVar) {
        cjfVar.zze = xlfVar;
        cjfVar.zzd |= 1;
    }

    public static void p(cjf cjfVar, boolean z) {
        cjfVar.zzd |= 2;
        cjfVar.zzf = z;
    }

    public static void q(cjf cjfVar, long j) {
        cjfVar.zzd |= 4;
        cjfVar.zzg = j;
    }

    public static void r(cjf cjfVar, int i) {
        cjfVar.zzd |= 64;
        cjfVar.zzk = i;
    }

    public static void s(cjf cjfVar, int i) {
        cjfVar.zzd |= 128;
        cjfVar.zzl = i;
    }

    public static void t(cjf cjfVar, int i) {
        cjfVar.zzd |= 1024;
        cjfVar.zzo = i;
    }

    public static void u(cjf cjfVar, boolean z) {
        cjfVar.zzd |= 2048;
        cjfVar.zzp = z;
    }

    public static void v(cjf cjfVar, int i) {
        cjfVar.zzd |= 4096;
        cjfVar.zzq = i;
    }

    public static void w(cjf cjfVar, int i) {
        cjfVar.zzd |= 8192;
        cjfVar.zzr = i;
    }

    public static void x(cjf cjfVar, boolean z) {
        cjfVar.zzd |= 16384;
        cjfVar.zzs = z;
    }

    @Override
    public final Object h(int i, luf lufVar) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            return null;
                        }
                        return zzb;
                    }
                    return new kuf(zzb);
                }
                return new luf();
            }
            return new iwf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", yef.n, "zzj", ule.f, "zzk", "zzl", "zzm", "zzn", hn7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
