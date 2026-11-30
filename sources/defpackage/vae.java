package defpackage;

import java.util.ArrayList;
public final class vae extends uwe {
    private static final vae zzg;
    private static volatile j5f zzh;
    private int zzc;
    private yae zzd;
    private abe zze;
    private rye zzf = a6f.d;

    static {
        vae vaeVar = new vae();
        zzg = vaeVar;
        uwe.g(vae.class, vaeVar);
    }

    public static uae l() {
        return (uae) ((qwe) zzg.d(5));
    }

    @Override
    public final Object d(int i) {
        j5f j5fVar;
        switch (sbe.a[i - 1]) {
            case 1:
                return new vae();
            case 2:
                return new qwe(zzg);
            case 3:
                return new y5f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", oae.class});
            case 4:
                return zzg;
            case 5:
                j5f j5fVar2 = zzh;
                if (j5fVar2 == null) {
                    synchronized (vae.class) {
                        j5f j5fVar3 = zzh;
                        j5fVar = j5fVar3;
                        if (j5fVar3 == null) {
                            ?? obj = new Object();
                            zzh = obj;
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

    public final void j(yae yaeVar) {
        this.zzd = yaeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        int i;
        rye ryeVar = this.zzf;
        if (!ryeVar.zza()) {
            int size = ryeVar.size();
            if (size == 0) {
                i = 10;
            } else {
                i = size << 1;
            }
            this.zzf = ryeVar.zza(i);
        }
        wme.a(arrayList, this.zzf);
    }
}
