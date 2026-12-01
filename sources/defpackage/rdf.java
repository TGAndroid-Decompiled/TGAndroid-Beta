package defpackage;
public final class rdf extends zof {
    private static final rdf zzb;
    private int zzd;
    private mgf zze;
    private boolean zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private yjf zzm;
    private int zzn;
    private int zzo;
    private boolean zzp;
    private int zzq;
    private int zzr;
    private boolean zzs;

    static {
        ?? zofVar = new zof();
        zzb = zofVar;
        zof.e(rdf.class, zofVar);
    }

    public static qdf l() {
        return (qdf) zzb.j();
    }

    public static qdf m(rdf rdfVar) {
        yof j = zzb.j();
        zof zofVar = j.a;
        if (!zofVar.equals(rdfVar)) {
            if (!j.b.g()) {
                zof zofVar2 = (zof) zofVar.h(4, null);
                uqf.c.a(zofVar2.getClass()).c(zofVar2, j.b);
                j.b = zofVar2;
            }
            zof zofVar3 = j.b;
            uqf.c.a(zofVar3.getClass()).c(zofVar3, rdfVar);
        }
        return (qdf) j;
    }

    public static rdf n() {
        return zzb;
    }

    public static void o(rdf rdfVar, mgf mgfVar) {
        rdfVar.zze = mgfVar;
        rdfVar.zzd |= 1;
    }

    public static void p(rdf rdfVar, boolean z) {
        rdfVar.zzd |= 2;
        rdfVar.zzf = z;
    }

    public static void q(rdf rdfVar, long j) {
        rdfVar.zzd |= 4;
        rdfVar.zzg = j;
    }

    public static void r(rdf rdfVar, int i) {
        rdfVar.zzd |= 64;
        rdfVar.zzk = i;
    }

    public static void s(rdf rdfVar, int i) {
        rdfVar.zzd |= 128;
        rdfVar.zzl = i;
    }

    public static void t(rdf rdfVar, int i) {
        rdfVar.zzd |= 1024;
        rdfVar.zzo = i;
    }

    public static void u(rdf rdfVar, boolean z) {
        rdfVar.zzd |= 2048;
        rdfVar.zzp = z;
    }

    public static void v(rdf rdfVar, int i) {
        rdfVar.zzd |= 4096;
        rdfVar.zzq = i;
    }

    public static void w(rdf rdfVar, int i) {
        rdfVar.zzd |= 8192;
        rdfVar.zzr = i;
    }

    public static void x(rdf rdfVar, boolean z) {
        rdfVar.zzd |= 16384;
        rdfVar.zzs = z;
    }

    @Override
    public final Object h(int i, zof zofVar) {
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
                    return new yof(zzb);
                }
                return new zof();
            }
            return new wqf(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဇ\u0001\u0003စ\u0002\u0004ဆ\u0003\u0005᠌\u0004\u0006᠌\u0005\u0007င\u0006\bင\u0007\tဉ\b\n᠌\t\u000bင\n\fဇ\u000b\rင\f\u000eင\r\u000fဇ\u000e", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", n9f.n, "zzj", jge.f, "zzk", "zzl", "zzm", "zzn", ck7.r, "zzo", "zzp", "zzq", "zzr", "zzs"});
        }
        return (byte) 1;
    }
}
