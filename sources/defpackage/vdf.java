package defpackage;
public final class vdf extends dpf {
    private static final vdf zzb;
    private int zzd;
    private qgf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private ckf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? dpfVar = new dpf();
        zzb = dpfVar;
        dpf.e(vdf.class, dpfVar);
    }

    public static udf l() {
        return (udf) zzb.j();
    }

    public static udf m(vdf vdfVar) {
        cpf j = zzb.j();
        dpf dpfVar = j.a;
        if (!dpfVar.equals(vdfVar)) {
            if (!j.b.g()) {
                dpf dpfVar2 = (dpf) dpfVar.h(4, null);
                yqf.c.a(dpfVar2.getClass()).c(dpfVar2, j.b);
                j.b = dpfVar2;
            }
            dpf dpfVar3 = j.b;
            yqf.c.a(dpfVar3.getClass()).c(dpfVar3, vdfVar);
        }
        return (udf) j;
    }

    public static vdf n() {
        return zzb;
    }

    public static void o(vdf vdfVar, qgf qgfVar) {
        vdfVar.zze = qgfVar;
        vdfVar.zzd |= 1;
    }

    public static void p(vdf vdfVar, boolean z) {
        vdfVar.zzd |= 2;
        vdfVar.zzf = z;
    }

    public static void q(vdf vdfVar, long j) {
        vdfVar.zzd |= 4;
        vdfVar.zzg = j;
    }

    public static void r(vdf vdfVar, int i) {
        vdfVar.zzd |= 64;
        vdfVar.zzk = i;
    }

    public static void s(vdf vdfVar, int i) {
        vdfVar.zzd |= 128;
        vdfVar.zzl = i;
    }

    public static void t(vdf vdfVar, int i) {
        vdfVar.zzd |= 1024;
        vdfVar.zzo = i;
    }

    public static void u(vdf vdfVar, boolean z) {
        vdfVar.zzd |= 2048;
        vdfVar.zzp = z;
    }

    public static void v(vdf vdfVar, int i) {
        vdfVar.zzd |= 4096;
        vdfVar.zzq = i;
    }

    public static void w(vdf vdfVar, int i) {
        vdfVar.zzd |= 8192;
        vdfVar.zzr = i;
    }

    public static void x(vdf vdfVar, boolean z) {
        vdfVar.zzd |= 16384;
        vdfVar.zzs = z;
    }

    @Override
    public final Object h(int i, dpf dpfVar) {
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
                    return new cpf(zzb);
                }
                return new dpf();
            }
            return new arf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", r9f.n, "zzj", nge.f, "zzk", "zzl", "zzm", "zzn", dk7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
