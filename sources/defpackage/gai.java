package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class gai extends pki {
    private static final gai zzb;
    private int zzd;
    private cci zze;
    private long zzf;
    private int zzg;
    private xki zzh;
    private xki zzi;
    private xki zzj;
    private xki zzk;

    static {
        gai gaiVar = new gai();
        zzb = gaiVar;
        pki.e(gai.class, gaiVar);
    }

    public gai() {
        lmi lmiVar = lmi.d;
        this.zzh = lmiVar;
        this.zzi = lmiVar;
        this.zzj = lmiVar;
        this.zzk = lmiVar;
    }

    public static eai l() {
        return (eai) zzb.j();
    }

    public static void m(gai gaiVar, cci cciVar) {
        gaiVar.zze = cciVar;
        gaiVar.zzd |= 1;
    }

    public static void n(gai gaiVar, long j) {
        gaiVar.zzd |= 2;
        gaiVar.zzf = j;
    }

    public static void o(gai gaiVar, ArrayList arrayList) {
        xki xkiVar = gaiVar.zzh;
        if (!((fji) xkiVar).a) {
            xkiVar = pki.b(xkiVar);
            gaiVar.zzh = xkiVar;
        }
        Charset charset = yki.a;
        if (xkiVar instanceof ArrayList) {
            ((ArrayList) xkiVar).ensureCapacity(arrayList.size() + xkiVar.size());
        }
        int size = xkiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = sh4.p(xkiVar.size() - size, "Element at index ", " is null.");
                int size3 = xkiVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        xkiVar.remove(size3);
                    } else {
                        i3g.j(p);
                        return;
                    }
                }
            } else {
                xkiVar.add(obj);
            }
        }
    }

    public static void p(gai gaiVar, ArrayList arrayList) {
        xki xkiVar = gaiVar.zzi;
        if (!((fji) xkiVar).a) {
            xkiVar = pki.b(xkiVar);
            gaiVar.zzi = xkiVar;
        }
        Charset charset = yki.a;
        if (xkiVar instanceof ArrayList) {
            ((ArrayList) xkiVar).ensureCapacity(arrayList.size() + xkiVar.size());
        }
        int size = xkiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = sh4.p(xkiVar.size() - size, "Element at index ", " is null.");
                int size3 = xkiVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        xkiVar.remove(size3);
                    } else {
                        i3g.j(p);
                        return;
                    }
                }
            } else {
                xkiVar.add(obj);
            }
        }
    }

    public static void q(gai gaiVar, ArrayList arrayList) {
        xki xkiVar = gaiVar.zzj;
        if (!((fji) xkiVar).a) {
            xkiVar = pki.b(xkiVar);
            gaiVar.zzj = xkiVar;
        }
        Charset charset = yki.a;
        if (xkiVar instanceof ArrayList) {
            ((ArrayList) xkiVar).ensureCapacity(arrayList.size() + xkiVar.size());
        }
        int size = xkiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = sh4.p(xkiVar.size() - size, "Element at index ", " is null.");
                int size3 = xkiVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        xkiVar.remove(size3);
                    } else {
                        i3g.j(p);
                        return;
                    }
                }
            } else {
                xkiVar.add(obj);
            }
        }
    }

    public static void r(gai gaiVar, ArrayList arrayList) {
        xki xkiVar = gaiVar.zzk;
        if (!((fji) xkiVar).a) {
            xkiVar = pki.b(xkiVar);
            gaiVar.zzk = xkiVar;
        }
        Charset charset = yki.a;
        if (xkiVar instanceof ArrayList) {
            ((ArrayList) xkiVar).ensureCapacity(arrayList.size() + xkiVar.size());
        }
        int size = xkiVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = sh4.p(xkiVar.size() - size, "Element at index ", " is null.");
                int size3 = xkiVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        xkiVar.remove(size3);
                    } else {
                        i3g.j(p);
                        return;
                    }
                }
            } else {
                xkiVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, pki pkiVar) {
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
                    return new oki(zzb);
                }
                return new gai();
            }
            return new mmi(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", yji.y, "zzh", cai.class, "zzi", z9i.class, "zzj", pai.class, "zzk", kai.class});
        }
        return (byte) 1;
    }
}
