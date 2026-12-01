package defpackage;
public final class udf extends cpf {
    private static final udf zzb;
    private int zzd;
    private pgf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private bkf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? cpfVar = new cpf();
        zzb = cpfVar;
        cpf.e(udf.class, cpfVar);
    }

    public static tdf l() {
        return (tdf) zzb.j();
    }

    public static tdf m(udf udfVar) {
        bpf j = zzb.j();
        cpf cpfVar = j.a;
        if (!cpfVar.equals(udfVar)) {
            if (!j.b.g()) {
                cpf cpfVar2 = (cpf) cpfVar.h(4, null);
                xqf.c.a(cpfVar2.getClass()).c(cpfVar2, j.b);
                j.b = cpfVar2;
            }
            cpf cpfVar3 = j.b;
            xqf.c.a(cpfVar3.getClass()).c(cpfVar3, udfVar);
        }
        return (tdf) j;
    }

    public static udf n() {
        return zzb;
    }

    public static void o(udf udfVar, pgf pgfVar) {
        udfVar.zze = pgfVar;
        udfVar.zzd |= 1;
    }

    public static void p(udf udfVar, boolean z) {
        udfVar.zzd |= 2;
        udfVar.zzf = z;
    }

    public static void q(udf udfVar, long j) {
        udfVar.zzd |= 4;
        udfVar.zzg = j;
    }

    public static void r(udf udfVar, int i) {
        udfVar.zzd |= 64;
        udfVar.zzk = i;
    }

    public static void s(udf udfVar, int i) {
        udfVar.zzd |= 128;
        udfVar.zzl = i;
    }

    public static void t(udf udfVar, int i) {
        udfVar.zzd |= 1024;
        udfVar.zzo = i;
    }

    public static void u(udf udfVar, boolean z) {
        udfVar.zzd |= 2048;
        udfVar.zzp = z;
    }

    public static void v(udf udfVar, int i) {
        udfVar.zzd |= 4096;
        udfVar.zzq = i;
    }

    public static void w(udf udfVar, int i) {
        udfVar.zzd |= 8192;
        udfVar.zzr = i;
    }

    public static void x(udf udfVar, boolean z) {
        udfVar.zzd |= 16384;
        udfVar.zzs = z;
    }

    @Override
    public final Object h(int i, cpf cpfVar) {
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
                    return new bpf(zzb);
                }
                return new cpf();
            }
            return new zqf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", q9f.n, "zzj", mge.f, "zzk", "zzl", "zzm", "zzn", dk7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
