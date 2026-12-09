package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class t3e extends yfe {
    private static final t3e zzb;
    private wge zzd = koe.e;

    static {
        t3e t3eVar = new t3e();
        zzb = t3eVar;
        yfe.k(t3e.class, t3eVar);
    }

    public static m3e n() {
        return (m3e) zzb.f();
    }

    public static void o(t3e t3eVar, ArrayList arrayList) {
        wge wgeVar = t3eVar.zzd;
        if (!((y5e) wgeVar).a) {
            wgeVar = wgeVar.zzd(wgeVar.size() << 1);
            t3eVar.zzd = wgeVar;
        }
        Charset charset = dhe.a;
        int size = arrayList.size();
        if (wgeVar instanceof ArrayList) {
            ((ArrayList) wgeVar).ensureCapacity(wgeVar.size() + size);
        } else if (wgeVar instanceof koe) {
            koe koeVar = (koe) wgeVar;
            int i = koeVar.c + size;
            int length = koeVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    koeVar.b = Arrays.copyOf(koeVar.b, length);
                } else {
                    koeVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = wgeVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String n = bh4.n(wgeVar.size() - size2, "Element at index ", " is null.");
                int size4 = wgeVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        wgeVar.remove(size4);
                    } else {
                        c9d.i(n);
                        return;
                    }
                }
            } else {
                wgeVar.add(obj);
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
                    return new aee(zzb);
                }
                return new t3e();
            }
            return new qoe(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", f3e.class});
        }
        return (byte) 1;
    }
}
