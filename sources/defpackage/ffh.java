package defpackage;
public final class ffh extends oqh {
    private static final ffh zzb;
    private int zzd;
    private aih zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private mlh zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? oqhVar = new oqh();
        zzb = oqhVar;
        oqh.e(ffh.class, oqhVar);
    }

    public static efh l() {
        return (efh) zzb.j();
    }

    public static efh m(ffh ffhVar) {
        nqh j = zzb.j();
        oqh oqhVar = j.a;
        if (!oqhVar.equals(ffhVar)) {
            if (!j.b.g()) {
                oqh oqhVar2 = (oqh) oqhVar.h(4, null);
                jsh.c.a(oqhVar2.getClass()).d(oqhVar2, j.b);
                j.b = oqhVar2;
            }
            oqh oqhVar3 = j.b;
            jsh.c.a(oqhVar3.getClass()).d(oqhVar3, ffhVar);
        }
        return (efh) j;
    }

    public static ffh n() {
        return zzb;
    }

    public static void o(ffh ffhVar, aih aihVar) {
        ffhVar.zze = aihVar;
        ffhVar.zzd |= 1;
    }

    public static void p(ffh ffhVar, boolean z) {
        ffhVar.zzd |= 2;
        ffhVar.zzf = z;
    }

    public static void q(ffh ffhVar, long j) {
        ffhVar.zzd |= 4;
        ffhVar.zzg = j;
    }

    public static void r(ffh ffhVar, int i) {
        ffhVar.zzd |= 64;
        ffhVar.zzk = i;
    }

    public static void s(ffh ffhVar, int i) {
        ffhVar.zzd |= 128;
        ffhVar.zzl = i;
    }

    public static void t(ffh ffhVar, int i) {
        ffhVar.zzd |= 1024;
        ffhVar.zzo = i;
    }

    public static void u(ffh ffhVar, boolean z) {
        ffhVar.zzd |= 2048;
        ffhVar.zzp = z;
    }

    public static void v(ffh ffhVar, int i) {
        ffhVar.zzd |= 4096;
        ffhVar.zzq = i;
    }

    public static void w(ffh ffhVar, int i) {
        ffhVar.zzd |= 8192;
        ffhVar.zzr = i;
    }

    public static void x(ffh ffhVar, boolean z) {
        ffhVar.zzd |= 16384;
        ffhVar.zzs = z;
    }

    @Override
    public final Object h(int i, oqh oqhVar) {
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
                    return new nqh(zzb);
                }
                return new oqh();
            }
            return new lsh(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", ihh.n, "zzj", ceh.n, "zzk", "zzl", "zzm", "zzn", bbh.s, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
