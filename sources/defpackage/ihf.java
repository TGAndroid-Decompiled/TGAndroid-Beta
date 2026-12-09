package defpackage;
public final class ihf extends qsf {
    private static final ihf zzb;
    private int zzd;
    private dkf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private pnf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? qsfVar = new qsf();
        zzb = qsfVar;
        qsf.e(ihf.class, qsfVar);
    }

    public static hhf l() {
        return (hhf) zzb.j();
    }

    public static hhf m(ihf ihfVar) {
        psf j = zzb.j();
        qsf qsfVar = j.a;
        if (!qsfVar.equals(ihfVar)) {
            if (!j.b.g()) {
                qsf qsfVar2 = (qsf) qsfVar.h(4, null);
                luf.c.a(qsfVar2.getClass()).d(qsfVar2, j.b);
                j.b = qsfVar2;
            }
            qsf qsfVar3 = j.b;
            luf.c.a(qsfVar3.getClass()).d(qsfVar3, ihfVar);
        }
        return (hhf) j;
    }

    public static ihf n() {
        return zzb;
    }

    public static void o(ihf ihfVar, dkf dkfVar) {
        ihfVar.zze = dkfVar;
        ihfVar.zzd |= 1;
    }

    public static void p(ihf ihfVar, boolean z) {
        ihfVar.zzd |= 2;
        ihfVar.zzf = z;
    }

    public static void q(ihf ihfVar, long j) {
        ihfVar.zzd |= 4;
        ihfVar.zzg = j;
    }

    public static void r(ihf ihfVar, int i) {
        ihfVar.zzd |= 64;
        ihfVar.zzk = i;
    }

    public static void s(ihf ihfVar, int i) {
        ihfVar.zzd |= 128;
        ihfVar.zzl = i;
    }

    public static void t(ihf ihfVar, int i) {
        ihfVar.zzd |= 1024;
        ihfVar.zzo = i;
    }

    public static void u(ihf ihfVar, boolean z) {
        ihfVar.zzd |= 2048;
        ihfVar.zzp = z;
    }

    public static void v(ihf ihfVar, int i) {
        ihfVar.zzd |= 4096;
        ihfVar.zzq = i;
    }

    public static void w(ihf ihfVar, int i) {
        ihfVar.zzd |= 8192;
        ihfVar.zzr = i;
    }

    public static void x(ihf ihfVar, boolean z) {
        ihfVar.zzd |= 16384;
        ihfVar.zzs = z;
    }

    @Override
    public final Object h(int i, qsf qsfVar) {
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
                    return new psf(zzb);
                }
                return new qsf();
            }
            return new nuf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", edf.n, "zzj", yje.f, "zzk", "zzl", "zzm", "zzn", um7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
