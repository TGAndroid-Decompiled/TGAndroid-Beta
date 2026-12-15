package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class fkf extends puf {
    private static final fkf zzb;
    private int zzd;
    private bmf zze;
    private long zzf;
    private int zzg;
    private xuf zzh;
    private xuf zzi;
    private xuf zzj;
    private xuf zzk;

    static {
        fkf fkfVar = new fkf();
        zzb = fkfVar;
        puf.e(fkf.class, fkfVar);
    }

    public fkf() {
        lwf lwfVar = lwf.d;
        this.zzh = lwfVar;
        this.zzi = lwfVar;
        this.zzj = lwfVar;
        this.zzk = lwfVar;
    }

    public static dkf l() {
        return (dkf) zzb.j();
    }

    public static void m(fkf fkfVar, bmf bmfVar) {
        fkfVar.zze = bmfVar;
        fkfVar.zzd |= 1;
    }

    public static void n(fkf fkfVar, long j) {
        fkfVar.zzd |= 2;
        fkfVar.zzf = j;
    }

    public static void o(fkf fkfVar, ArrayList arrayList) {
        xuf xufVar = fkfVar.zzh;
        if (!((ftf) xufVar).a) {
            xufVar = puf.b(xufVar);
            fkfVar.zzh = xufVar;
        }
        Charset charset = yuf.a;
        if (xufVar instanceof ArrayList) {
            ((ArrayList) xufVar).ensureCapacity(arrayList.size() + xufVar.size());
        }
        int size = xufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = jo4.n(xufVar.size() - size, "Element at index ", " is null.");
                int size3 = xufVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        xufVar.remove(size3);
                    } else {
                        bbd.f(n);
                        return;
                    }
                }
            } else {
                xufVar.add(obj);
            }
        }
    }

    public static void p(fkf fkfVar, ArrayList arrayList) {
        xuf xufVar = fkfVar.zzi;
        if (!((ftf) xufVar).a) {
            xufVar = puf.b(xufVar);
            fkfVar.zzi = xufVar;
        }
        Charset charset = yuf.a;
        if (xufVar instanceof ArrayList) {
            ((ArrayList) xufVar).ensureCapacity(arrayList.size() + xufVar.size());
        }
        int size = xufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = jo4.n(xufVar.size() - size, "Element at index ", " is null.");
                int size3 = xufVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        xufVar.remove(size3);
                    } else {
                        bbd.f(n);
                        return;
                    }
                }
            } else {
                xufVar.add(obj);
            }
        }
    }

    public static void q(fkf fkfVar, ArrayList arrayList) {
        xuf xufVar = fkfVar.zzj;
        if (!((ftf) xufVar).a) {
            xufVar = puf.b(xufVar);
            fkfVar.zzj = xufVar;
        }
        Charset charset = yuf.a;
        if (xufVar instanceof ArrayList) {
            ((ArrayList) xufVar).ensureCapacity(arrayList.size() + xufVar.size());
        }
        int size = xufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = jo4.n(xufVar.size() - size, "Element at index ", " is null.");
                int size3 = xufVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        xufVar.remove(size3);
                    } else {
                        bbd.f(n);
                        return;
                    }
                }
            } else {
                xufVar.add(obj);
            }
        }
    }

    public static void r(fkf fkfVar, ArrayList arrayList) {
        xuf xufVar = fkfVar.zzk;
        if (!((ftf) xufVar).a) {
            xufVar = puf.b(xufVar);
            fkfVar.zzk = xufVar;
        }
        Charset charset = yuf.a;
        if (xufVar instanceof ArrayList) {
            ((ArrayList) xufVar).ensureCapacity(arrayList.size() + xufVar.size());
        }
        int size = xufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = jo4.n(xufVar.size() - size, "Element at index ", " is null.");
                int size3 = xufVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        xufVar.remove(size3);
                    } else {
                        bbd.f(n);
                        return;
                    }
                }
            } else {
                xufVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, puf pufVar) {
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
                    return new ouf(zzb);
                }
                return new fkf();
            }
            return new mwf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", cif.y, "zzh", bkf.class, "zzi", yjf.class, "zzj", okf.class, "zzk", jkf.class});
        }
        return (byte) 1;
    }
}
