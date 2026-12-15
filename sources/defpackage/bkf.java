package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class bkf extends luf {
    private static final bkf zzb;
    private int zzd;
    private xlf zze;
    private long zzf;
    private int zzg;
    private tuf zzh;
    private tuf zzi;
    private tuf zzj;
    private tuf zzk;

    static {
        bkf bkfVar = new bkf();
        zzb = bkfVar;
        luf.e(bkf.class, bkfVar);
    }

    public bkf() {
        hwf hwfVar = hwf.d;
        this.zzh = hwfVar;
        this.zzi = hwfVar;
        this.zzj = hwfVar;
        this.zzk = hwfVar;
    }

    public static zjf l() {
        return (zjf) zzb.j();
    }

    public static void m(bkf bkfVar, xlf xlfVar) {
        bkfVar.zze = xlfVar;
        bkfVar.zzd |= 1;
    }

    public static void n(bkf bkfVar, long j) {
        bkfVar.zzd |= 2;
        bkfVar.zzf = j;
    }

    public static void o(bkf bkfVar, ArrayList arrayList) {
        tuf tufVar = bkfVar.zzh;
        if (!((btf) tufVar).a) {
            tufVar = luf.b(tufVar);
            bkfVar.zzh = tufVar;
        }
        Charset charset = uuf.a;
        if (tufVar instanceof ArrayList) {
            ((ArrayList) tufVar).ensureCapacity(arrayList.size() + tufVar.size());
        }
        int size = tufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = io4.n(tufVar.size() - size, "Element at index ", " is null.");
                int size3 = tufVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        tufVar.remove(size3);
                    } else {
                        xad.f(n);
                        return;
                    }
                }
            } else {
                tufVar.add(obj);
            }
        }
    }

    public static void p(bkf bkfVar, ArrayList arrayList) {
        tuf tufVar = bkfVar.zzi;
        if (!((btf) tufVar).a) {
            tufVar = luf.b(tufVar);
            bkfVar.zzi = tufVar;
        }
        Charset charset = uuf.a;
        if (tufVar instanceof ArrayList) {
            ((ArrayList) tufVar).ensureCapacity(arrayList.size() + tufVar.size());
        }
        int size = tufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = io4.n(tufVar.size() - size, "Element at index ", " is null.");
                int size3 = tufVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        tufVar.remove(size3);
                    } else {
                        xad.f(n);
                        return;
                    }
                }
            } else {
                tufVar.add(obj);
            }
        }
    }

    public static void q(bkf bkfVar, ArrayList arrayList) {
        tuf tufVar = bkfVar.zzj;
        if (!((btf) tufVar).a) {
            tufVar = luf.b(tufVar);
            bkfVar.zzj = tufVar;
        }
        Charset charset = uuf.a;
        if (tufVar instanceof ArrayList) {
            ((ArrayList) tufVar).ensureCapacity(arrayList.size() + tufVar.size());
        }
        int size = tufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = io4.n(tufVar.size() - size, "Element at index ", " is null.");
                int size3 = tufVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        tufVar.remove(size3);
                    } else {
                        xad.f(n);
                        return;
                    }
                }
            } else {
                tufVar.add(obj);
            }
        }
    }

    public static void r(bkf bkfVar, ArrayList arrayList) {
        tuf tufVar = bkfVar.zzk;
        if (!((btf) tufVar).a) {
            tufVar = luf.b(tufVar);
            bkfVar.zzk = tufVar;
        }
        Charset charset = uuf.a;
        if (tufVar instanceof ArrayList) {
            ((ArrayList) tufVar).ensureCapacity(arrayList.size() + tufVar.size());
        }
        int size = tufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = io4.n(tufVar.size() - size, "Element at index ", " is null.");
                int size3 = tufVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        tufVar.remove(size3);
                    } else {
                        xad.f(n);
                        return;
                    }
                }
            } else {
                tufVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, luf lufVar) {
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
                    return new kuf(zzb);
                }
                return new bkf();
            }
            return new iwf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", yhf.y, "zzh", xjf.class, "zzi", ujf.class, "zzj", kkf.class, "zzk", fkf.class});
        }
        return (byte) 1;
    }
}
