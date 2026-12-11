package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class m3e extends rfe {
    private static final m3e zzb;
    private pge zzd = coe.e;

    static {
        m3e m3eVar = new m3e();
        zzb = m3eVar;
        rfe.k(m3e.class, m3eVar);
    }

    public static f3e n() {
        return (f3e) zzb.f();
    }

    public static void o(m3e m3eVar, ArrayList arrayList) {
        pge pgeVar = m3eVar.zzd;
        if (!((r5e) pgeVar).a) {
            pgeVar = pgeVar.zzd(pgeVar.size() << 1);
            m3eVar.zzd = pgeVar;
        }
        Charset charset = wge.a;
        int size = arrayList.size();
        if (pgeVar instanceof ArrayList) {
            ((ArrayList) pgeVar).ensureCapacity(pgeVar.size() + size);
        } else if (pgeVar instanceof coe) {
            coe coeVar = (coe) pgeVar;
            int i = coeVar.c + size;
            int length = coeVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    coeVar.b = Arrays.copyOf(coeVar.b, length);
                } else {
                    coeVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = pgeVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String n = ah4.n(pgeVar.size() - size2, "Element at index ", " is null.");
                int size4 = pgeVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        pgeVar.remove(size4);
                    } else {
                        t8d.i(n);
                        return;
                    }
                }
            } else {
                pgeVar.add(obj);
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
                    return new tde(zzb);
                }
                return new m3e();
            }
            return new ioe(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", y2e.class});
        }
        return (byte) 1;
    }
}
