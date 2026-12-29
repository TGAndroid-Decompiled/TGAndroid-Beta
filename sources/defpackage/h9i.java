package defpackage;
public final class h9i extends pki {
    private static final h9i zzb;
    private int zzd;
    private cci zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private ofi zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? pkiVar = new pki();
        zzb = pkiVar;
        pki.e(h9i.class, pkiVar);
    }

    public static g9i l() {
        return (g9i) zzb.j();
    }

    public static g9i m(h9i h9iVar) {
        oki j = zzb.j();
        pki pkiVar = j.a;
        if (!pkiVar.equals(h9iVar)) {
            if (!j.b.g()) {
                pki pkiVar2 = (pki) pkiVar.h(4, null);
                kmi.c.a(pkiVar2.getClass()).c(pkiVar2, j.b);
                j.b = pkiVar2;
            }
            pki pkiVar3 = j.b;
            kmi.c.a(pkiVar3.getClass()).c(pkiVar3, h9iVar);
        }
        return (g9i) j;
    }

    public static h9i n() {
        return zzb;
    }

    public static void o(h9i h9iVar, cci cciVar) {
        h9iVar.zze = cciVar;
        h9iVar.zzd |= 1;
    }

    public static void p(h9i h9iVar, boolean z) {
        h9iVar.zzd |= 2;
        h9iVar.zzf = z;
    }

    public static void q(h9i h9iVar, long j) {
        h9iVar.zzd |= 4;
        h9iVar.zzg = j;
    }

    public static void r(h9i h9iVar, int i) {
        h9iVar.zzd |= 64;
        h9iVar.zzk = i;
    }

    public static void s(h9i h9iVar, int i) {
        h9iVar.zzd |= 128;
        h9iVar.zzl = i;
    }

    public static void t(h9i h9iVar, int i) {
        h9iVar.zzd |= 1024;
        h9iVar.zzo = i;
    }

    public static void u(h9i h9iVar, boolean z) {
        h9iVar.zzd |= 2048;
        h9iVar.zzp = z;
    }

    public static void v(h9i h9iVar, int i) {
        h9iVar.zzd |= 4096;
        h9iVar.zzq = i;
    }

    public static void w(h9i h9iVar, int i) {
        h9iVar.zzd |= 8192;
        h9iVar.zzr = i;
    }

    public static void x(h9i h9iVar, boolean z) {
        h9iVar.zzd |= 16384;
        h9iVar.zzs = z;
    }

    @Override
    public final Object h(int i, pki pkiVar) {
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
                    return new oki(zzb);
                }
                return new pki();
            }
            return new mmi(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", jbi.n, "zzj", d8i.n, "zzk", "zzl", "zzm", "zzn", d5i.s, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
