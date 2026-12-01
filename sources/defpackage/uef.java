package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class uef extends dpf {
    private static final uef zzb;
    private int zzd;
    private qgf zze;
    private long zzf;
    private int zzg;
    private lpf zzh;
    private lpf zzi;
    private lpf zzj;
    private lpf zzk;

    static {
        uef uefVar = new uef();
        zzb = uefVar;
        dpf.e(uef.class, uefVar);
    }

    public uef() {
        zqf zqfVar = zqf.d;
        this.zzh = zqfVar;
        this.zzi = zqfVar;
        this.zzj = zqfVar;
        this.zzk = zqfVar;
    }

    public static sef l() {
        return (sef) zzb.j();
    }

    public static void m(uef uefVar, qgf qgfVar) {
        uefVar.zze = qgfVar;
        uefVar.zzd |= 1;
    }

    public static void n(uef uefVar, long j) {
        uefVar.zzd |= 2;
        uefVar.zzf = j;
    }

    public static void o(uef uefVar, ArrayList arrayList) {
        lpf lpfVar = uefVar.zzh;
        if (!((tnf) lpfVar).a) {
            lpfVar = dpf.b(lpfVar);
            uefVar.zzh = lpfVar;
        }
        Charset charset = mpf.a;
        if (lpfVar instanceof ArrayList) {
            ((ArrayList) lpfVar).ensureCapacity(arrayList.size() + lpfVar.size());
        }
        int size = lpfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = nf4.o(lpfVar.size() - size, "Element at index ", " is null.");
                int size3 = lpfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        lpfVar.remove(size3);
                    } else {
                        u5d.j(o);
                        return;
                    }
                }
            } else {
                lpfVar.add(obj);
            }
        }
    }

    public static void p(uef uefVar, ArrayList arrayList) {
        lpf lpfVar = uefVar.zzi;
        if (!((tnf) lpfVar).a) {
            lpfVar = dpf.b(lpfVar);
            uefVar.zzi = lpfVar;
        }
        Charset charset = mpf.a;
        if (lpfVar instanceof ArrayList) {
            ((ArrayList) lpfVar).ensureCapacity(arrayList.size() + lpfVar.size());
        }
        int size = lpfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = nf4.o(lpfVar.size() - size, "Element at index ", " is null.");
                int size3 = lpfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        lpfVar.remove(size3);
                    } else {
                        u5d.j(o);
                        return;
                    }
                }
            } else {
                lpfVar.add(obj);
            }
        }
    }

    public static void q(uef uefVar, ArrayList arrayList) {
        lpf lpfVar = uefVar.zzj;
        if (!((tnf) lpfVar).a) {
            lpfVar = dpf.b(lpfVar);
            uefVar.zzj = lpfVar;
        }
        Charset charset = mpf.a;
        if (lpfVar instanceof ArrayList) {
            ((ArrayList) lpfVar).ensureCapacity(arrayList.size() + lpfVar.size());
        }
        int size = lpfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = nf4.o(lpfVar.size() - size, "Element at index ", " is null.");
                int size3 = lpfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        lpfVar.remove(size3);
                    } else {
                        u5d.j(o);
                        return;
                    }
                }
            } else {
                lpfVar.add(obj);
            }
        }
    }

    public static void r(uef uefVar, ArrayList arrayList) {
        lpf lpfVar = uefVar.zzk;
        if (!((tnf) lpfVar).a) {
            lpfVar = dpf.b(lpfVar);
            uefVar.zzk = lpfVar;
        }
        Charset charset = mpf.a;
        if (lpfVar instanceof ArrayList) {
            ((ArrayList) lpfVar).ensureCapacity(arrayList.size() + lpfVar.size());
        }
        int size = lpfVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String o = nf4.o(lpfVar.size() - size, "Element at index ", " is null.");
                int size3 = lpfVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        lpfVar.remove(size3);
                    } else {
                        u5d.j(o);
                        return;
                    }
                }
            } else {
                lpfVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, dpf dpfVar) {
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
                    return new cpf(zzb);
                }
                return new uef();
            }
            return new arf(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", rcf.y, "zzh", qef.class, "zzi", mef.class, "zzj", dff.class, "zzk", yef.class});
        }
        return (byte) 1;
    }
}
