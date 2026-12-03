package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class f1e extends kde {
    private static final f1e zzb;
    private iee zzd = wle.e;

    static {
        f1e f1eVar = new f1e();
        zzb = f1eVar;
        kde.k(f1e.class, f1eVar);
    }

    public static y0e n() {
        return (y0e) zzb.f();
    }

    public static void o(f1e f1eVar, ArrayList arrayList) {
        iee ieeVar = f1eVar.zzd;
        if (!((k3e) ieeVar).a) {
            ieeVar = ieeVar.zzd(ieeVar.size() << 1);
            f1eVar.zzd = ieeVar;
        }
        Charset charset = pee.a;
        int size = arrayList.size();
        if (ieeVar instanceof ArrayList) {
            ((ArrayList) ieeVar).ensureCapacity(ieeVar.size() + size);
        } else if (ieeVar instanceof wle) {
            wle wleVar = (wle) ieeVar;
            int i = wleVar.c + size;
            int length = wleVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    wleVar.b = Arrays.copyOf(wleVar.b, length);
                } else {
                    wleVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = ieeVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String n = ig4.n(ieeVar.size() - size2, "Element at index ", " is null.");
                int size4 = ieeVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        ieeVar.remove(size4);
                    } else {
                        g7d.j(n);
                        return;
                    }
                }
            } else {
                ieeVar.add(obj);
            }
        }
    }

    @Override
    public final Object d(int i) {
        int i2 = i - 1;
        if (i2 != 0) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 == 5) {
                            return zzb;
                        }
                        throw null;
                    }
                    return new mbe(zzb);
                }
                return new f1e();
            }
            return new cme(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", r0e.class});
        }
        return (byte) 1;
    }
}
