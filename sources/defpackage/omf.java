package defpackage;
public final class omf extends xxf {
    private static final omf zzb;
    private int zzd;
    private jpf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private wsf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? xxfVar = new xxf();
        zzb = xxfVar;
        xxf.e(omf.class, xxfVar);
    }

    public static nmf l() {
        return (nmf) zzb.j();
    }

    public static nmf m(omf omfVar) {
        wxf j = zzb.j();
        xxf xxfVar = j.a;
        if (!xxfVar.equals(omfVar)) {
            if (!j.b.g()) {
                xxf xxfVar2 = (xxf) xxfVar.h(4, null);
                szf.c.a(xxfVar2.getClass()).c(xxfVar2, j.b);
                j.b = xxfVar2;
            }
            xxf xxfVar3 = j.b;
            szf.c.a(xxfVar3.getClass()).c(xxfVar3, omfVar);
        }
        return (nmf) j;
    }

    public static omf n() {
        return zzb;
    }

    public static void o(omf omfVar, jpf jpfVar) {
        omfVar.zze = jpfVar;
        omfVar.zzd |= 1;
    }

    public static void p(omf omfVar, boolean z) {
        omfVar.zzd |= 2;
        omfVar.zzf = z;
    }

    public static void q(omf omfVar, long j) {
        omfVar.zzd |= 4;
        omfVar.zzg = j;
    }

    public static void r(omf omfVar, int i) {
        omfVar.zzd |= 64;
        omfVar.zzk = i;
    }

    public static void s(omf omfVar, int i) {
        omfVar.zzd |= 128;
        omfVar.zzl = i;
    }

    public static void t(omf omfVar, int i) {
        omfVar.zzd |= 1024;
        omfVar.zzo = i;
    }

    public static void u(omf omfVar, boolean z) {
        omfVar.zzd |= 2048;
        omfVar.zzp = z;
    }

    public static void v(omf omfVar, int i) {
        omfVar.zzd |= 4096;
        omfVar.zzq = i;
    }

    public static void w(omf omfVar, int i) {
        omfVar.zzd |= 8192;
        omfVar.zzr = i;
    }

    public static void x(omf omfVar, boolean z) {
        omfVar.zzd |= 16384;
        omfVar.zzs = z;
    }

    @Override
    public final Object h(int i, xxf xxfVar) {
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
                    return new wxf(zzb);
                }
                return new xxf();
            }
            return new uzf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", kif.n, "zzj", gpe.f, "zzk", "zzl", "zzm", "zzn", mo7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
