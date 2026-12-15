package defpackage;

import java.util.List;
public final class oge extends t2f {
    private static final oge zzl;
    private static volatile jbf zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private q4f zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private q4f zzk;

    static {
        oge ogeVar = new oge();
        zzl = ogeVar;
        t2f.g(oge.class, ogeVar);
    }

    public oge() {
        acf acfVar = acf.d;
        this.zzf = acfVar;
        this.zzh = "";
        this.zzk = acfVar;
    }

    public static nge m() {
        return (nge) ((p2f) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        jbf jbfVar;
        switch (she.a[i - 1]) {
            case 1:
                return new oge();
            case 2:
                return new p2f(zzl);
            case 3:
                return new ybf(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", iie.c, "zzh", "zzi", "zzj", "zzk", che.class});
            case 4:
                return zzl;
            case 5:
                jbf jbfVar2 = zzm;
                if (jbfVar2 == null) {
                    synchronized (oge.class) {
                        jbf jbfVar3 = zzm;
                        jbfVar = jbfVar3;
                        if (jbfVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            jbfVar = obj;
                        }
                    }
                    return jbfVar;
                }
                return jbfVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                oad.b();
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
        q4f q4fVar = this.zzk;
        if (!q4fVar.zza()) {
            int size = q4fVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = q4fVar.zza(i);
        }
        wse.a(list, this.zzk);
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
