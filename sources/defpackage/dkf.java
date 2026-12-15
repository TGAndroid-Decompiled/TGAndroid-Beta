package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class dkf extends nuf {
    private static final dkf zzb;
    private int zzd;
    private zlf zze;
    private long zzf;
    private int zzg;
    private vuf zzh;
    private vuf zzi;
    private vuf zzj;
    private vuf zzk;

    static {
        dkf dkfVar = new dkf();
        zzb = dkfVar;
        nuf.e(dkf.class, dkfVar);
    }

    public dkf() {
        jwf jwfVar = jwf.d;
        this.zzh = jwfVar;
        this.zzi = jwfVar;
        this.zzj = jwfVar;
        this.zzk = jwfVar;
    }

    public static bkf l() {
        return (bkf) zzb.j();
    }

    public static void m(dkf dkfVar, zlf zlfVar) {
        dkfVar.zze = zlfVar;
        dkfVar.zzd |= 1;
    }

    public static void n(dkf dkfVar, long j) {
        dkfVar.zzd |= 2;
        dkfVar.zzf = j;
    }

    public static void o(dkf dkfVar, ArrayList arrayList) {
        vuf vufVar = dkfVar.zzh;
        if (!((dtf) vufVar).a) {
            vufVar = nuf.b(vufVar);
            dkfVar.zzh = vufVar;
        }
        Charset charset = wuf.a;
        if (vufVar instanceof ArrayList) {
            ((ArrayList) vufVar).ensureCapacity(arrayList.size() + vufVar.size());
        }
        int size = vufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = jo4.n(vufVar.size() - size, "Element at index ", " is null.");
                int size3 = vufVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        vufVar.remove(size3);
                    } else {
                        zad.f(n);
                        return;
                    }
                }
            } else {
                vufVar.add(obj);
            }
        }
    }

    public static void p(dkf dkfVar, ArrayList arrayList) {
        vuf vufVar = dkfVar.zzi;
        if (!((dtf) vufVar).a) {
            vufVar = nuf.b(vufVar);
            dkfVar.zzi = vufVar;
        }
        Charset charset = wuf.a;
        if (vufVar instanceof ArrayList) {
            ((ArrayList) vufVar).ensureCapacity(arrayList.size() + vufVar.size());
        }
        int size = vufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = jo4.n(vufVar.size() - size, "Element at index ", " is null.");
                int size3 = vufVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        vufVar.remove(size3);
                    } else {
                        zad.f(n);
                        return;
                    }
                }
            } else {
                vufVar.add(obj);
            }
        }
    }

    public static void q(dkf dkfVar, ArrayList arrayList) {
        vuf vufVar = dkfVar.zzj;
        if (!((dtf) vufVar).a) {
            vufVar = nuf.b(vufVar);
            dkfVar.zzj = vufVar;
        }
        Charset charset = wuf.a;
        if (vufVar instanceof ArrayList) {
            ((ArrayList) vufVar).ensureCapacity(arrayList.size() + vufVar.size());
        }
        int size = vufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = jo4.n(vufVar.size() - size, "Element at index ", " is null.");
                int size3 = vufVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        vufVar.remove(size3);
                    } else {
                        zad.f(n);
                        return;
                    }
                }
            } else {
                vufVar.add(obj);
            }
        }
    }

    public static void r(dkf dkfVar, ArrayList arrayList) {
        vuf vufVar = dkfVar.zzk;
        if (!((dtf) vufVar).a) {
            vufVar = nuf.b(vufVar);
            dkfVar.zzk = vufVar;
        }
        Charset charset = wuf.a;
        if (vufVar instanceof ArrayList) {
            ((ArrayList) vufVar).ensureCapacity(arrayList.size() + vufVar.size());
        }
        int size = vufVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String n = jo4.n(vufVar.size() - size, "Element at index ", " is null.");
                int size3 = vufVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        vufVar.remove(size3);
                    } else {
                        zad.f(n);
                        return;
                    }
                }
            } else {
                vufVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, nuf nufVar) {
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
                    return new muf(zzb);
                }
                return new dkf();
            }
            return new kwf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", aif.y, "zzh", zjf.class, "zzi", wjf.class, "zzj", mkf.class, "zzk", hkf.class});
        }
        return (byte) 1;
    }
}
