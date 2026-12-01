package defpackage;

import java.util.List;
public final class nbe extends txe {
    private static final nbe zzl;
    private static volatile i6f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private qze zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private qze zzk;

    static {
        nbe nbeVar = new nbe();
        zzl = nbeVar;
        txe.g(nbe.class, nbeVar);
    }

    public nbe() {
        z6f z6fVar = z6f.d;
        this.zzf = z6fVar;
        this.zzh = "";
        this.zzk = z6fVar;
    }

    public static mbe m() {
        return (mbe) ((pxe) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        i6f i6fVar;
        switch (rce.a[i - 1]) {
            case 1:
                return new nbe();
            case 2:
                return new pxe(zzl);
            case 3:
                return new x6f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", hde.c, "zzh", "zzi", "zzj", "zzk", bce.class});
            case 4:
                return zzl;
            case 5:
                i6f i6fVar2 = zzm;
                if (i6fVar2 == null) {
                    synchronized (nbe.class) {
                        i6f i6fVar3 = zzm;
                        i6fVar = i6fVar3;
                        if (i6fVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            i6fVar = obj;
                        }
                    }
                    return i6fVar;
                }
                return i6fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                p5d.b();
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
        qze qzeVar = this.zzk;
        if (!qzeVar.zza()) {
            int size = qzeVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = qzeVar.zza(i);
        }
        vne.a(list, this.zzk);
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
