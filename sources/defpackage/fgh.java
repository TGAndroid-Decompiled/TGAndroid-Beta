package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class fgh extends oqh {
    private static final fgh zzb;
    private int zzd;
    private aih zze;
    private long zzf;
    private int zzg;
    private wqh zzh;
    private wqh zzi;
    private wqh zzj;
    private wqh zzk;

    static {
        fgh fghVar = new fgh();
        zzb = fghVar;
        oqh.e(fgh.class, fghVar);
    }

    public fgh() {
        ksh kshVar = ksh.d;
        this.zzh = kshVar;
        this.zzi = kshVar;
        this.zzj = kshVar;
        this.zzk = kshVar;
    }

    public static dgh l() {
        return (dgh) zzb.j();
    }

    public static void m(fgh fghVar, aih aihVar) {
        fghVar.zze = aihVar;
        fghVar.zzd |= 1;
    }

    public static void n(fgh fghVar, long j) {
        fghVar.zzd |= 2;
        fghVar.zzf = j;
    }

    public static void o(fgh fghVar, ArrayList arrayList) {
        wqh wqhVar = fghVar.zzh;
        if (!((dph) wqhVar).a) {
            wqhVar = oqh.b(wqhVar);
            fghVar.zzh = wqhVar;
        }
        Charset charset = xqh.a;
        if (wqhVar instanceof ArrayList) {
            ((ArrayList) wqhVar).ensureCapacity(arrayList.size() + wqhVar.size());
        }
        int size = wqhVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = kl4.p(wqhVar.size() - size, "Element at index ", " is null.");
                int size3 = wqhVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        wqhVar.remove(size3);
                    } else {
                        yaf.i(p);
                        return;
                    }
                }
            } else {
                wqhVar.add(obj);
            }
        }
    }

    public static void p(fgh fghVar, ArrayList arrayList) {
        wqh wqhVar = fghVar.zzi;
        if (!((dph) wqhVar).a) {
            wqhVar = oqh.b(wqhVar);
            fghVar.zzi = wqhVar;
        }
        Charset charset = xqh.a;
        if (wqhVar instanceof ArrayList) {
            ((ArrayList) wqhVar).ensureCapacity(arrayList.size() + wqhVar.size());
        }
        int size = wqhVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = kl4.p(wqhVar.size() - size, "Element at index ", " is null.");
                int size3 = wqhVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        wqhVar.remove(size3);
                    } else {
                        yaf.i(p);
                        return;
                    }
                }
            } else {
                wqhVar.add(obj);
            }
        }
    }

    public static void q(fgh fghVar, ArrayList arrayList) {
        wqh wqhVar = fghVar.zzj;
        if (!((dph) wqhVar).a) {
            wqhVar = oqh.b(wqhVar);
            fghVar.zzj = wqhVar;
        }
        Charset charset = xqh.a;
        if (wqhVar instanceof ArrayList) {
            ((ArrayList) wqhVar).ensureCapacity(arrayList.size() + wqhVar.size());
        }
        int size = wqhVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = kl4.p(wqhVar.size() - size, "Element at index ", " is null.");
                int size3 = wqhVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        wqhVar.remove(size3);
                    } else {
                        yaf.i(p);
                        return;
                    }
                }
            } else {
                wqhVar.add(obj);
            }
        }
    }

    public static void r(fgh fghVar, ArrayList arrayList) {
        wqh wqhVar = fghVar.zzk;
        if (!((dph) wqhVar).a) {
            wqhVar = oqh.b(wqhVar);
            fghVar.zzk = wqhVar;
        }
        Charset charset = xqh.a;
        if (wqhVar instanceof ArrayList) {
            ((ArrayList) wqhVar).ensureCapacity(arrayList.size() + wqhVar.size());
        }
        int size = wqhVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = kl4.p(wqhVar.size() - size, "Element at index ", " is null.");
                int size3 = wqhVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        wqhVar.remove(size3);
                    } else {
                        yaf.i(p);
                        return;
                    }
                }
            } else {
                wqhVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, oqh oqhVar) {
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
                    return new nqh(zzb);
                }
                return new fgh();
            }
            return new lsh(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", wph.y, "zzh", bgh.class, "zzi", xfh.class, "zzj", ogh.class, "zzk", jgh.class});
        }
        return (byte) 1;
    }
}
