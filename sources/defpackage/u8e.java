package defpackage;

import java.util.List;
public final class u8e extends bve {
    private static final u8e zzl;
    private static volatile r3f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private ywe zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private ywe zzk;

    static {
        u8e u8eVar = new u8e();
        zzl = u8eVar;
        bve.g(u8e.class, u8eVar);
    }

    public u8e() {
        i4f i4fVar = i4f.d;
        this.zzf = i4fVar;
        this.zzh = "";
        this.zzk = i4fVar;
    }

    public static t8e m() {
        return (t8e) ((xue) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new u8e();
            case 2:
                return new xue(zzl);
            case 3:
                return new g4f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", oae.c, "zzh", "zzi", "zzj", "zzk", i9e.class});
            case 4:
                return zzl;
            case 5:
                r3f r3fVar2 = zzm;
                if (r3fVar2 == null) {
                    synchronized (u8e.class) {
                        r3f r3fVar3 = zzm;
                        r3fVar = r3fVar3;
                        if (r3fVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            r3fVar = obj;
                        }
                    }
                    return r3fVar;
                }
                return r3fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                m6d.a();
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
        ywe yweVar = this.zzk;
        if (!yweVar.zza()) {
            int size = yweVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = yweVar.zza(i);
        }
        ele.a(list, this.zzk);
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
