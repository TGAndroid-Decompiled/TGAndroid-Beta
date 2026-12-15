package defpackage;
public final class ejf extends nuf {
    private static final ejf zzb;
    private int zzd;
    private zlf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private lpf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? nufVar = new nuf();
        zzb = nufVar;
        nuf.e(ejf.class, nufVar);
    }

    public static djf l() {
        return (djf) zzb.j();
    }

    public static djf m(ejf ejfVar) {
        muf j = zzb.j();
        nuf nufVar = j.a;
        if (!nufVar.equals(ejfVar)) {
            if (!j.b.g()) {
                nuf nufVar2 = (nuf) nufVar.h(4, null);
                iwf.c.a(nufVar2.getClass()).c(nufVar2, j.b);
                j.b = nufVar2;
            }
            nuf nufVar3 = j.b;
            iwf.c.a(nufVar3.getClass()).c(nufVar3, ejfVar);
        }
        return (djf) j;
    }

    public static ejf n() {
        return zzb;
    }

    public static void o(ejf ejfVar, zlf zlfVar) {
        ejfVar.zze = zlfVar;
        ejfVar.zzd |= 1;
    }

    public static void p(ejf ejfVar, boolean z) {
        ejfVar.zzd |= 2;
        ejfVar.zzf = z;
    }

    public static void q(ejf ejfVar, long j) {
        ejfVar.zzd |= 4;
        ejfVar.zzg = j;
    }

    public static void r(ejf ejfVar, int i) {
        ejfVar.zzd |= 64;
        ejfVar.zzk = i;
    }

    public static void s(ejf ejfVar, int i) {
        ejfVar.zzd |= 128;
        ejfVar.zzl = i;
    }

    public static void t(ejf ejfVar, int i) {
        ejfVar.zzd |= 1024;
        ejfVar.zzo = i;
    }

    public static void u(ejf ejfVar, boolean z) {
        ejfVar.zzd |= 2048;
        ejfVar.zzp = z;
    }

    public static void v(ejf ejfVar, int i) {
        ejfVar.zzd |= 4096;
        ejfVar.zzq = i;
    }

    public static void w(ejf ejfVar, int i) {
        ejfVar.zzd |= 8192;
        ejfVar.zzr = i;
    }

    public static void x(ejf ejfVar, boolean z) {
        ejfVar.zzd |= 16384;
        ejfVar.zzs = z;
    }

    @Override
    public final Object h(int i, nuf nufVar) {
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
                    return new muf(zzb);
                }
                return new nuf();
            }
            return new kwf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", aff.n, "zzj", wle.f, "zzk", "zzl", "zzm", "zzn", in7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
