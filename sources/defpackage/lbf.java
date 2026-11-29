package defpackage;
public final class lbf extends umf {
    private static final lbf zzb;
    private int zzd;
    private hef zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private thf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? umfVar = new umf();
        zzb = umfVar;
        umf.e(lbf.class, umfVar);
    }

    public static kbf l() {
        return (kbf) zzb.j();
    }

    public static kbf m(lbf lbfVar) {
        tmf j = zzb.j();
        umf umfVar = j.a;
        if (!umfVar.equals(lbfVar)) {
            if (!j.b.g()) {
                umf umfVar2 = (umf) umfVar.h(4, null);
                pof.c.a(umfVar2.getClass()).c(umfVar2, j.b);
                j.b = umfVar2;
            }
            umf umfVar3 = j.b;
            pof.c.a(umfVar3.getClass()).c(umfVar3, lbfVar);
        }
        return (kbf) j;
    }

    public static lbf n() {
        return zzb;
    }

    public static void o(lbf lbfVar, hef hefVar) {
        lbfVar.zze = hefVar;
        lbfVar.zzd |= 1;
    }

    public static void p(lbf lbfVar, boolean z) {
        lbfVar.zzd |= 2;
        lbfVar.zzf = z;
    }

    public static void q(lbf lbfVar, long j) {
        lbfVar.zzd |= 4;
        lbfVar.zzg = j;
    }

    public static void r(lbf lbfVar, int i) {
        lbfVar.zzd |= 64;
        lbfVar.zzk = i;
    }

    public static void s(lbf lbfVar, int i) {
        lbfVar.zzd |= 128;
        lbfVar.zzl = i;
    }

    public static void t(lbf lbfVar, int i) {
        lbfVar.zzd |= 1024;
        lbfVar.zzo = i;
    }

    public static void u(lbf lbfVar, boolean z) {
        lbfVar.zzd |= 2048;
        lbfVar.zzp = z;
    }

    public static void v(lbf lbfVar, int i) {
        lbfVar.zzd |= 4096;
        lbfVar.zzq = i;
    }

    public static void w(lbf lbfVar, int i) {
        lbfVar.zzd |= 8192;
        lbfVar.zzr = i;
    }

    public static void x(lbf lbfVar, boolean z) {
        lbfVar.zzd |= 16384;
        lbfVar.zzs = z;
    }

    @Override
    public final Object h(int i, umf umfVar) {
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
                    return new tmf(zzb);
                }
                return new umf();
            }
            return new rof(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", i7f.n, "zzj", dee.f, "zzk", "zzl", "zzm", "zzn", vi7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
