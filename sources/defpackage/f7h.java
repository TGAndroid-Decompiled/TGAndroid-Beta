package defpackage;

import java.util.List;
public final class f7h extends ith {
    private static final f7h zzl;
    private static volatile x1i zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private fvh zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private fvh zzk;

    static {
        f7h f7hVar = new f7h();
        zzl = f7hVar;
        ith.g(f7h.class, f7hVar);
    }

    public f7h() {
        p2i p2iVar = p2i.d;
        this.zzf = p2iVar;
        this.zzh = "";
        this.zzk = p2iVar;
    }

    public static e7h m() {
        return (e7h) ((eth) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        x1i x1iVar;
        switch (j8h.a[i - 1]) {
            case 1:
                return new f7h();
            case 2:
                return new eth(zzl);
            case 3:
                return new n2i(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", z8h.c, "zzh", "zzi", "zzj", "zzk", t7h.class});
            case 4:
                return zzl;
            case 5:
                x1i x1iVar2 = zzm;
                if (x1iVar2 == null) {
                    synchronized (f7h.class) {
                        x1i x1iVar3 = zzm;
                        x1iVar = x1iVar3;
                        if (x1iVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            x1iVar = obj;
                        }
                    }
                    return x1iVar;
                }
                return x1iVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                i3g.b();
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
        fvh fvhVar = this.zzk;
        if (!fvhVar.zza()) {
            int size = fvhVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = fvhVar.zza(i);
        }
        ljh.a(list, this.zzk);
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
