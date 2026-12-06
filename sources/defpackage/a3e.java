package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class a3e extends ffe {
    private static final a3e zzb;
    private dge zzd = rne.e;

    static {
        a3e a3eVar = new a3e();
        zzb = a3eVar;
        ffe.k(a3e.class, a3eVar);
    }

    public static t2e n() {
        return (t2e) zzb.f();
    }

    public static void o(a3e a3eVar, ArrayList arrayList) {
        dge dgeVar = a3eVar.zzd;
        if (!((f5e) dgeVar).a) {
            dgeVar = dgeVar.zzd(dgeVar.size() << 1);
            a3eVar.zzd = dgeVar;
        }
        Charset charset = kge.a;
        int size = arrayList.size();
        if (dgeVar instanceof ArrayList) {
            ((ArrayList) dgeVar).ensureCapacity(dgeVar.size() + size);
        } else if (dgeVar instanceof rne) {
            rne rneVar = (rne) dgeVar;
            int i = rneVar.c + size;
            int length = rneVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    rneVar.b = Arrays.copyOf(rneVar.b, length);
                } else {
                    rneVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = dgeVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String n = xg4.n(dgeVar.size() - size2, "Element at index ", " is null.");
                int size4 = dgeVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        dgeVar.remove(size4);
                    } else {
                        i8d.i(n);
                        return;
                    }
                }
            } else {
                dgeVar.add(obj);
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
                    return new hde(zzb);
                }
                return new a3e();
            }
            return new xne(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", m2e.class});
        }
        return (byte) 1;
    }
}
