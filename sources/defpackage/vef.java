package defpackage;
public final class vef extends dqf {
    private static final vef zzb;
    private int zzd;
    private qhf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private clf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? dqfVar = new dqf();
        zzb = dqfVar;
        dqf.e(vef.class, dqfVar);
    }

    public static uef l() {
        return (uef) zzb.j();
    }

    public static uef m(vef vefVar) {
        cqf j = zzb.j();
        dqf dqfVar = j.a;
        if (!dqfVar.equals(vefVar)) {
            if (!j.b.g()) {
                dqf dqfVar2 = (dqf) dqfVar.h(4, null);
                yrf.c.a(dqfVar2.getClass()).c(dqfVar2, j.b);
                j.b = dqfVar2;
            }
            dqf dqfVar3 = j.b;
            yrf.c.a(dqfVar3.getClass()).c(dqfVar3, vefVar);
        }
        return (uef) j;
    }

    public static vef n() {
        return zzb;
    }

    public static void o(vef vefVar, qhf qhfVar) {
        vefVar.zze = qhfVar;
        vefVar.zzd |= 1;
    }

    public static void p(vef vefVar, boolean z) {
        vefVar.zzd |= 2;
        vefVar.zzf = z;
    }

    public static void q(vef vefVar, long j) {
        vefVar.zzd |= 4;
        vefVar.zzg = j;
    }

    public static void r(vef vefVar, int i) {
        vefVar.zzd |= 64;
        vefVar.zzk = i;
    }

    public static void s(vef vefVar, int i) {
        vefVar.zzd |= 128;
        vefVar.zzl = i;
    }

    public static void t(vef vefVar, int i) {
        vefVar.zzd |= 1024;
        vefVar.zzo = i;
    }

    public static void u(vef vefVar, boolean z) {
        vefVar.zzd |= 2048;
        vefVar.zzp = z;
    }

    public static void v(vef vefVar, int i) {
        vefVar.zzd |= 4096;
        vefVar.zzq = i;
    }

    public static void w(vef vefVar, int i) {
        vefVar.zzd |= 8192;
        vefVar.zzr = i;
    }

    public static void x(vef vefVar, boolean z) {
        vefVar.zzd |= 16384;
        vefVar.zzs = z;
    }

    @Override
    public final Object h(int i, dqf dqfVar) {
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
                    return new cqf(zzb);
                }
                return new dqf();
            }
            return new asf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", raf.n, "zzj", lhe.f, "zzk", "zzl", "zzm", "zzn", xk7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
