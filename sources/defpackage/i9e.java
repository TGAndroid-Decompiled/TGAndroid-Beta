package defpackage;

import java.util.List;
public final class i9e extends nve {
    private static final i9e zzl;
    private static volatile d4f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private kxe zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private kxe zzk;

    static {
        i9e i9eVar = new i9e();
        zzl = i9eVar;
        nve.g(i9e.class, i9eVar);
    }

    public i9e() {
        u4f u4fVar = u4f.d;
        this.zzf = u4fVar;
        this.zzh = "";
        this.zzk = u4fVar;
    }

    public static h9e m() {
        return (h9e) ((jve) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        d4f d4fVar;
        switch (mae.a[i - 1]) {
            case 1:
                return new i9e();
            case 2:
                return new jve(zzl);
            case 3:
                return new s4f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", cbe.c, "zzh", "zzi", "zzj", "zzk", w9e.class});
            case 4:
                return zzl;
            case 5:
                d4f d4fVar2 = zzm;
                if (d4fVar2 == null) {
                    synchronized (i9e.class) {
                        d4f d4fVar3 = zzm;
                        d4fVar = d4fVar3;
                        if (d4fVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            d4fVar = obj;
                        }
                    }
                    return d4fVar;
                }
                return d4fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                w3d.b();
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
        kxe kxeVar = this.zzk;
        if (!kxeVar.zza()) {
            int size = kxeVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = kxeVar.zza(i);
        }
        qle.a(list, this.zzk);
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
