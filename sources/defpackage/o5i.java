package defpackage;
public final class o5i extends vgi {
    private static final o5i zzb;
    private int zzd;
    private j8i zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private ubi zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? vgiVar = new vgi();
        zzb = vgiVar;
        vgi.e(o5i.class, vgiVar);
    }

    public static n5i l() {
        return (n5i) zzb.j();
    }

    public static n5i m(o5i o5iVar) {
        ugi j = zzb.j();
        vgi vgiVar = j.a;
        if (!vgiVar.equals(o5iVar)) {
            if (!j.b.g()) {
                vgi vgiVar2 = (vgi) vgiVar.h(4, null);
                qii.c.a(vgiVar2.getClass()).c(vgiVar2, j.b);
                j.b = vgiVar2;
            }
            vgi vgiVar3 = j.b;
            qii.c.a(vgiVar3.getClass()).c(vgiVar3, o5iVar);
        }
        return (n5i) j;
    }

    public static o5i n() {
        return zzb;
    }

    public static void o(o5i o5iVar, j8i j8iVar) {
        o5iVar.zze = j8iVar;
        o5iVar.zzd |= 1;
    }

    public static void p(o5i o5iVar, boolean z) {
        o5iVar.zzd |= 2;
        o5iVar.zzf = z;
    }

    public static void q(o5i o5iVar, long j) {
        o5iVar.zzd |= 4;
        o5iVar.zzg = j;
    }

    public static void r(o5i o5iVar, int i) {
        o5iVar.zzd |= 64;
        o5iVar.zzk = i;
    }

    public static void s(o5i o5iVar, int i) {
        o5iVar.zzd |= 128;
        o5iVar.zzl = i;
    }

    public static void t(o5i o5iVar, int i) {
        o5iVar.zzd |= 1024;
        o5iVar.zzo = i;
    }

    public static void u(o5i o5iVar, boolean z) {
        o5iVar.zzd |= 2048;
        o5iVar.zzp = z;
    }

    public static void v(o5i o5iVar, int i) {
        o5iVar.zzd |= 4096;
        o5iVar.zzq = i;
    }

    public static void w(o5i o5iVar, int i) {
        o5iVar.zzd |= 8192;
        o5iVar.zzr = i;
    }

    public static void x(o5i o5iVar, boolean z) {
        o5iVar.zzd |= 16384;
        o5iVar.zzs = z;
    }

    @Override
    public final Object h(int i, vgi vgiVar) {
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
                    return new ugi(zzb);
                }
                return new vgi();
            }
            return new sii(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", q7i.n, "zzj", k4i.n, "zzk", "zzl", "zzm", "zzn", k1i.s, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
