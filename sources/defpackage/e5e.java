package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class e5e extends jhe {
    private static final e5e zzb;
    private hie zzd = vpe.e;

    static {
        e5e e5eVar = new e5e();
        zzb = e5eVar;
        jhe.k(e5e.class, e5eVar);
    }

    public static x4e n() {
        return (x4e) zzb.f();
    }

    public static void o(e5e e5eVar, ArrayList arrayList) {
        hie hieVar = e5eVar.zzd;
        if (!((j7e) hieVar).a) {
            hieVar = hieVar.zzd(hieVar.size() << 1);
            e5eVar.zzd = hieVar;
        }
        Charset charset = oie.a;
        int size = arrayList.size();
        if (hieVar instanceof ArrayList) {
            ((ArrayList) hieVar).ensureCapacity(hieVar.size() + size);
        } else if (hieVar instanceof vpe) {
            vpe vpeVar = (vpe) hieVar;
            int i = vpeVar.c + size;
            int length = vpeVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    vpeVar.b = Arrays.copyOf(vpeVar.b, length);
                } else {
                    vpeVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = hieVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String n = go4.n(hieVar.size() - size2, "Element at index ", " is null.");
                int size4 = hieVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        hieVar.remove(size4);
                    } else {
                        oad.f(n);
                        return;
                    }
                }
            } else {
                hieVar.add(obj);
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
                    return new lfe(zzb);
                }
                return new e5e();
            }
            return new bqe(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", q4e.class});
        }
        return (byte) 1;
    }
}
