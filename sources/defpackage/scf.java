package defpackage;
public final class scf extends aof {
    private static final scf zzb;
    private int zzd;
    private nff zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private zif zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? aofVar = new aof();
        zzb = aofVar;
        aof.e(scf.class, aofVar);
    }

    public static rcf l() {
        return (rcf) zzb.j();
    }

    public static rcf m(scf scfVar) {
        znf j = zzb.j();
        aof aofVar = j.a;
        if (!aofVar.equals(scfVar)) {
            if (!j.b.g()) {
                aof aofVar2 = (aof) aofVar.h(4, null);
                vpf.c.a(aofVar2.getClass()).c(aofVar2, j.b);
                j.b = aofVar2;
            }
            aof aofVar3 = j.b;
            vpf.c.a(aofVar3.getClass()).c(aofVar3, scfVar);
        }
        return (rcf) j;
    }

    public static scf n() {
        return zzb;
    }

    public static void o(scf scfVar, nff nffVar) {
        scfVar.zze = nffVar;
        scfVar.zzd |= 1;
    }

    public static void p(scf scfVar, boolean z) {
        scfVar.zzd |= 2;
        scfVar.zzf = z;
    }

    public static void q(scf scfVar, long j) {
        scfVar.zzd |= 4;
        scfVar.zzg = j;
    }

    public static void r(scf scfVar, int i) {
        scfVar.zzd |= 64;
        scfVar.zzk = i;
    }

    public static void s(scf scfVar, int i) {
        scfVar.zzd |= 128;
        scfVar.zzl = i;
    }

    public static void t(scf scfVar, int i) {
        scfVar.zzd |= 1024;
        scfVar.zzo = i;
    }

    public static void u(scf scfVar, boolean z) {
        scfVar.zzd |= 2048;
        scfVar.zzp = z;
    }

    public static void v(scf scfVar, int i) {
        scfVar.zzd |= 4096;
        scfVar.zzq = i;
    }

    public static void w(scf scfVar, int i) {
        scfVar.zzd |= 8192;
        scfVar.zzr = i;
    }

    public static void x(scf scfVar, boolean z) {
        scfVar.zzd |= 16384;
        scfVar.zzs = z;
    }

    @Override
    public final Object h(int i, aof aofVar) {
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
                    return new znf(zzb);
                }
                return new aof();
            }
            return new xpf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", o8f.n, "zzj", jfe.f, "zzk", "zzl", "zzm", "zzn", cj7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
