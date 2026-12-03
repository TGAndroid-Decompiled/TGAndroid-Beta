package defpackage;
public final class uef extends cqf {
    private static final uef zzb;
    private int zzd;
    private phf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private blf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? cqfVar = new cqf();
        zzb = cqfVar;
        cqf.e(uef.class, cqfVar);
    }

    public static tef l() {
        return (tef) zzb.j();
    }

    public static tef m(uef uefVar) {
        bqf j = zzb.j();
        cqf cqfVar = j.a;
        if (!cqfVar.equals(uefVar)) {
            if (!j.b.g()) {
                cqf cqfVar2 = (cqf) cqfVar.h(4, null);
                xrf.c.a(cqfVar2.getClass()).c(cqfVar2, j.b);
                j.b = cqfVar2;
            }
            cqf cqfVar3 = j.b;
            xrf.c.a(cqfVar3.getClass()).c(cqfVar3, uefVar);
        }
        return (tef) j;
    }

    public static uef n() {
        return zzb;
    }

    public static void o(uef uefVar, phf phfVar) {
        uefVar.zze = phfVar;
        uefVar.zzd |= 1;
    }

    public static void p(uef uefVar, boolean z) {
        uefVar.zzd |= 2;
        uefVar.zzf = z;
    }

    public static void q(uef uefVar, long j) {
        uefVar.zzd |= 4;
        uefVar.zzg = j;
    }

    public static void r(uef uefVar, int i) {
        uefVar.zzd |= 64;
        uefVar.zzk = i;
    }

    public static void s(uef uefVar, int i) {
        uefVar.zzd |= 128;
        uefVar.zzl = i;
    }

    public static void t(uef uefVar, int i) {
        uefVar.zzd |= 1024;
        uefVar.zzo = i;
    }

    public static void u(uef uefVar, boolean z) {
        uefVar.zzd |= 2048;
        uefVar.zzp = z;
    }

    public static void v(uef uefVar, int i) {
        uefVar.zzd |= 4096;
        uefVar.zzq = i;
    }

    public static void w(uef uefVar, int i) {
        uefVar.zzd |= 8192;
        uefVar.zzr = i;
    }

    public static void x(uef uefVar, boolean z) {
        uefVar.zzd |= 16384;
        uefVar.zzs = z;
    }

    @Override
    public final Object h(int i, cqf cqfVar) {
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
                    return new bqf(zzb);
                }
                return new cqf();
            }
            return new zrf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", qaf.n, "zzj", khe.f, "zzk", "zzl", "zzm", "zzn", xk7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
