package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class ihf extends rrf {
    private static final ihf zzb;
    private int zzd;
    private ejf zze;
    private long zzf;
    private int zzg;
    private zrf zzh;
    private zrf zzi;
    private zrf zzj;
    private zrf zzk;

    static {
        ihf ihfVar = new ihf();
        zzb = ihfVar;
        rrf.e(ihf.class, ihfVar);
    }

    public ihf() {
        ntf ntfVar = ntf.d;
        this.zzh = ntfVar;
        this.zzi = ntfVar;
        this.zzj = ntfVar;
        this.zzk = ntfVar;
    }

    public static ghf l() {
        return (ghf) zzb.j();
    }

    public static void m(ihf ihfVar, ejf ejfVar) {
        ihfVar.zze = ejfVar;
        ihfVar.zzd |= 1;
    }

    public static void n(ihf ihfVar, long j) {
        ihfVar.zzd |= 2;
        ihfVar.zzf = j;
    }

    public static void o(ihf ihfVar, ArrayList arrayList) {
        zrf zrfVar = ihfVar.zzh;
        if (!((hqf) zrfVar).a) {
            zrfVar = rrf.b(zrfVar);
            ihfVar.zzh = zrfVar;
        }
        Charset charset = asf.a;
        if (zrfVar instanceof ArrayList) {
            ((ArrayList) zrfVar).ensureCapacity(arrayList.size() + zrfVar.size());
        }
        int size = zrfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = tg4.o(zrfVar.size() - size, "Element at index ", " is null.");
                int size3 = zrfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        zrfVar.remove(size3);
                    } else {
                        b8d.i(o);
                        return;
                    }
                }
            } else {
                zrfVar.add(obj);
            }
        }
    }

    public static void p(ihf ihfVar, ArrayList arrayList) {
        zrf zrfVar = ihfVar.zzi;
        if (!((hqf) zrfVar).a) {
            zrfVar = rrf.b(zrfVar);
            ihfVar.zzi = zrfVar;
        }
        Charset charset = asf.a;
        if (zrfVar instanceof ArrayList) {
            ((ArrayList) zrfVar).ensureCapacity(arrayList.size() + zrfVar.size());
        }
        int size = zrfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = tg4.o(zrfVar.size() - size, "Element at index ", " is null.");
                int size3 = zrfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        zrfVar.remove(size3);
                    } else {
                        b8d.i(o);
                        return;
                    }
                }
            } else {
                zrfVar.add(obj);
            }
        }
    }

    public static void q(ihf ihfVar, ArrayList arrayList) {
        zrf zrfVar = ihfVar.zzj;
        if (!((hqf) zrfVar).a) {
            zrfVar = rrf.b(zrfVar);
            ihfVar.zzj = zrfVar;
        }
        Charset charset = asf.a;
        if (zrfVar instanceof ArrayList) {
            ((ArrayList) zrfVar).ensureCapacity(arrayList.size() + zrfVar.size());
        }
        int size = zrfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = tg4.o(zrfVar.size() - size, "Element at index ", " is null.");
                int size3 = zrfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        zrfVar.remove(size3);
                    } else {
                        b8d.i(o);
                        return;
                    }
                }
            } else {
                zrfVar.add(obj);
            }
        }
    }

    public static void r(ihf ihfVar, ArrayList arrayList) {
        zrf zrfVar = ihfVar.zzk;
        if (!((hqf) zrfVar).a) {
            zrfVar = rrf.b(zrfVar);
            ihfVar.zzk = zrfVar;
        }
        Charset charset = asf.a;
        if (zrfVar instanceof ArrayList) {
            ((ArrayList) zrfVar).ensureCapacity(arrayList.size() + zrfVar.size());
        }
        int size = zrfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = tg4.o(zrfVar.size() - size, "Element at index ", " is null.");
                int size3 = zrfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        zrfVar.remove(size3);
                    } else {
                        b8d.i(o);
                        return;
                    }
                }
            } else {
                zrfVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, rrf rrfVar) {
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
                    return new qrf(zzb);
                }
                return new ihf();
            }
            return new otf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", fff.y, "zzh", ehf.class, "zzi", ahf.class, "zzj", rhf.class, "zzk", mhf.class});
        }
        return (byte) 1;
    }
}
