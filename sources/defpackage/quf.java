package defpackage;
public final class quf extends y5g {
    private static final quf zzb;
    private int zzd;
    private lxf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private x0g zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? y5gVar = new y5g();
        zzb = y5gVar;
        y5g.e(quf.class, y5gVar);
    }

    public static puf l() {
        return (puf) zzb.j();
    }

    public static puf m(quf qufVar) {
        x5g j = zzb.j();
        y5g y5gVar = j.a;
        if (!y5gVar.equals(qufVar)) {
            if (!j.b.g()) {
                y5g y5gVar2 = (y5g) y5gVar.h(4, null);
                t7g.c.a(y5gVar2.getClass()).c(y5gVar2, j.b);
                j.b = y5gVar2;
            }
            y5g y5gVar3 = j.b;
            t7g.c.a(y5gVar3.getClass()).c(y5gVar3, qufVar);
        }
        return (puf) j;
    }

    public static quf n() {
        return zzb;
    }

    public static void o(quf qufVar, lxf lxfVar) {
        qufVar.zze = lxfVar;
        qufVar.zzd |= 1;
    }

    public static void p(quf qufVar, boolean z) {
        qufVar.zzd |= 2;
        qufVar.zzf = z;
    }

    public static void q(quf qufVar, long j) {
        qufVar.zzd |= 4;
        qufVar.zzg = j;
    }

    public static void r(quf qufVar, int i) {
        qufVar.zzd |= 64;
        qufVar.zzk = i;
    }

    public static void s(quf qufVar, int i) {
        qufVar.zzd |= 128;
        qufVar.zzl = i;
    }

    public static void t(quf qufVar, int i) {
        qufVar.zzd |= 1024;
        qufVar.zzo = i;
    }

    public static void u(quf qufVar, boolean z) {
        qufVar.zzd |= 2048;
        qufVar.zzp = z;
    }

    public static void v(quf qufVar, int i) {
        qufVar.zzd |= 4096;
        qufVar.zzq = i;
    }

    public static void w(quf qufVar, int i) {
        qufVar.zzd |= 8192;
        qufVar.zzr = i;
    }

    public static void x(quf qufVar, boolean z) {
        qufVar.zzd |= 16384;
        qufVar.zzs = z;
    }

    @Override
    public final Object h(int i, y5g y5gVar) {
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
                    return new x5g(zzb);
                }
                return new y5g();
            }
            return new v7g(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", twf.n, "zzj", ntf.n, "zzk", "zzl", "zzm", "zzn", mqf.s, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
