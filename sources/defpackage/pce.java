package defpackage;

import java.util.List;
public final class pce extends uye {
    private static final pce zzl;
    private static volatile k7f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private r0f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private r0f zzk;

    static {
        pce pceVar = new pce();
        zzl = pceVar;
        uye.g(pce.class, pceVar);
    }

    public pce() {
        b8f b8fVar = b8f.d;
        this.zzf = b8fVar;
        this.zzh = "";
        this.zzk = b8fVar;
    }

    public static oce m() {
        return (oce) ((qye) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        k7f k7fVar;
        switch (tde.a[i - 1]) {
            case 1:
                return new pce();
            case 2:
                return new qye(zzl);
            case 3:
                return new z7f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", jee.c, "zzh", "zzi", "zzj", "zzk", dde.class});
            case 4:
                return zzl;
            case 5:
                k7f k7fVar2 = zzm;
                if (k7fVar2 == null) {
                    synchronized (pce.class) {
                        k7f k7fVar3 = zzm;
                        k7fVar = k7fVar3;
                        if (k7fVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            k7fVar = obj;
                        }
                    }
                    return k7fVar;
                }
                return k7fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                g7d.b();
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
        r0f r0fVar = this.zzk;
        if (!r0fVar.zza()) {
            int size = r0fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = r0fVar.zza(i);
        }
        xoe.a(list, this.zzk);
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
