package defpackage;

import java.util.List;
public final class lke extends q6f {
    private static final lke zzl;
    private static volatile gff zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private n8f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private n8f zzk;

    static {
        lke lkeVar = new lke();
        zzl = lkeVar;
        q6f.g(lke.class, lkeVar);
    }

    public lke() {
        xff xffVar = xff.d;
        this.zzf = xffVar;
        this.zzh = "";
        this.zzk = xffVar;
    }

    public static kke m() {
        return (kke) ((m6f) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        gff gffVar;
        switch (ple.a[i - 1]) {
            case 1:
                return new lke();
            case 2:
                return new m6f(zzl);
            case 3:
                return new vff(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", fme.c, "zzh", "zzi", "zzj", "zzk", zke.class});
            case 4:
                return zzl;
            case 5:
                gff gffVar2 = zzm;
                if (gffVar2 == null) {
                    synchronized (lke.class) {
                        gff gffVar3 = zzm;
                        gffVar = gffVar3;
                        if (gffVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            gffVar = obj;
                        }
                    }
                    return gffVar;
                }
                return gffVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                hed.b();
                break;
        }
        return null;
    }

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        int i;
        n8f n8fVar = this.zzk;
        if (!n8fVar.zza()) {
            int size = n8fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = n8fVar.zza(i);
        }
        swe.a(list, this.zzk);
    }

    public final void l(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void n(long j) {
        this.zzc |= 32;
        this.zzj = j;
    }
}
