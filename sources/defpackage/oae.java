package defpackage;

import java.util.List;
public final class oae extends uwe {
    private static final oae zzl;
    private static volatile j5f zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private rye zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private rye zzk;

    static {
        oae oaeVar = new oae();
        zzl = oaeVar;
        uwe.g(oae.class, oaeVar);
    }

    public oae() {
        a6f a6fVar = a6f.d;
        this.zzf = a6fVar;
        this.zzh = "";
        this.zzk = a6fVar;
    }

    public static nae m() {
        return (nae) ((qwe) zzl.d(5));
    }

    @Override
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new oae();
            case 2:
                return new qwe(zzl);
            case 3:
                return new y5f(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", ice.c, "zzh", "zzi", "zzj", "zzk", cbe.class});
            case 4:
                return zzl;
            case 5:
                j5f j5fVar2 = zzm;
                if (j5fVar2 == null) {
                    synchronized (oae.class) {
                        j5f j5fVar3 = zzm;
                        j5fVar = j5fVar3;
                        if (j5fVar3 == null) {
                            ?? obj = new Object();
                            zzm = obj;
                            j5fVar = obj;
                        }
                    }
                    return j5fVar;
                }
                return j5fVar2;
            case 6:
                return (byte) 1;
            case 7:
                break;
            default:
                p4d.b();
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
        rye ryeVar = this.zzk;
        if (!ryeVar.zza()) {
            int size = ryeVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzk = ryeVar.zza(i);
        }
        wme.a(list, this.zzk);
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
