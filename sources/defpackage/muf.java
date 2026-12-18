package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
public final class muf extends v4g {
    private static final muf zzb;
    private int zzd;
    private hwf zze;
    private long zzf;
    private int zzg;
    private d5g zzh;
    private d5g zzi;
    private d5g zzj;
    private d5g zzk;

    static {
        muf mufVar = new muf();
        zzb = mufVar;
        v4g.e(muf.class, mufVar);
    }

    public muf() {
        r6g r6gVar = r6g.d;
        this.zzh = r6gVar;
        this.zzi = r6gVar;
        this.zzj = r6gVar;
        this.zzk = r6gVar;
    }

    public static kuf l() {
        return (kuf) zzb.j();
    }

    public static void m(muf mufVar, hwf hwfVar) {
        mufVar.zze = hwfVar;
        mufVar.zzd |= 1;
    }

    public static void n(muf mufVar, long j) {
        mufVar.zzd |= 2;
        mufVar.zzf = j;
    }

    public static void o(muf mufVar, ArrayList arrayList) {
        d5g d5gVar = mufVar.zzh;
        if (!((l3g) d5gVar).a) {
            d5gVar = v4g.b(d5gVar);
            mufVar.zzh = d5gVar;
        }
        Charset charset = e5g.a;
        if (d5gVar instanceof ArrayList) {
            ((ArrayList) d5gVar).ensureCapacity(arrayList.size() + d5gVar.size());
        }
        int size = d5gVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = nk4.p(d5gVar.size() - size, "Element at index ", " is null.");
                int size3 = d5gVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        d5gVar.remove(size3);
                    } else {
                        ild.c(p);
                        return;
                    }
                }
            } else {
                d5gVar.add(obj);
            }
        }
    }

    public static void p(muf mufVar, ArrayList arrayList) {
        d5g d5gVar = mufVar.zzi;
        if (!((l3g) d5gVar).a) {
            d5gVar = v4g.b(d5gVar);
            mufVar.zzi = d5gVar;
        }
        Charset charset = e5g.a;
        if (d5gVar instanceof ArrayList) {
            ((ArrayList) d5gVar).ensureCapacity(arrayList.size() + d5gVar.size());
        }
        int size = d5gVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = nk4.p(d5gVar.size() - size, "Element at index ", " is null.");
                int size3 = d5gVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        d5gVar.remove(size3);
                    } else {
                        ild.c(p);
                        return;
                    }
                }
            } else {
                d5gVar.add(obj);
            }
        }
    }

    public static void q(muf mufVar, ArrayList arrayList) {
        d5g d5gVar = mufVar.zzj;
        if (!((l3g) d5gVar).a) {
            d5gVar = v4g.b(d5gVar);
            mufVar.zzj = d5gVar;
        }
        Charset charset = e5g.a;
        if (d5gVar instanceof ArrayList) {
            ((ArrayList) d5gVar).ensureCapacity(arrayList.size() + d5gVar.size());
        }
        int size = d5gVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = nk4.p(d5gVar.size() - size, "Element at index ", " is null.");
                int size3 = d5gVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        d5gVar.remove(size3);
                    } else {
                        ild.c(p);
                        return;
                    }
                }
            } else {
                d5gVar.add(obj);
            }
        }
    }

    public static void r(muf mufVar, ArrayList arrayList) {
        d5g d5gVar = mufVar.zzk;
        if (!((l3g) d5gVar).a) {
            d5gVar = v4g.b(d5gVar);
            mufVar.zzk = d5gVar;
        }
        Charset charset = e5g.a;
        if (d5gVar instanceof ArrayList) {
            ((ArrayList) d5gVar).ensureCapacity(arrayList.size() + d5gVar.size());
        }
        int size = d5gVar.size();
        int size2 = arrayList.size();
        int i = 0;
        while (i < size2) {
            Object obj = arrayList.get(i);
            i++;
            if (obj == null) {
                String p = nk4.p(d5gVar.size() - size, "Element at index ", " is null.");
                int size3 = d5gVar.size();
                while (true) {
                    size3--;
                    if (size3 >= size) {
                        d5gVar.remove(size3);
                    } else {
                        ild.c(p);
                        return;
                    }
                }
            } else {
                d5gVar.add(obj);
            }
        }
    }

    @Override
    public final Object h(int i, v4g v4gVar) {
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
                    return new u4g(zzb);
                }
                return new muf();
            }
            return new s6g(zzb, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0004\u0000\u0001ဉ\u0000\u0002စ\u0001\u0003᠌\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007\u001b", new Object[]{"zzd", "zze", "zzf", "zzg", e4g.y, "zzh", iuf.class, "zzi", euf.class, "zzj", vuf.class, "zzk", quf.class});
        }
        return (byte) 1;
    }
}
