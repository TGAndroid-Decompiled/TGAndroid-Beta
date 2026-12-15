package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class s5e extends xhe {
    private static final s5e zzb;
    private vie zzd = jqe.e;

    static {
        s5e s5eVar = new s5e();
        zzb = s5eVar;
        xhe.k(s5e.class, s5eVar);
    }

    public static l5e n() {
        return (l5e) zzb.f();
    }

    public static void o(s5e s5eVar, ArrayList arrayList) {
        vie vieVar = s5eVar.zzd;
        if (!((x7e) vieVar).a) {
            vieVar = vieVar.zzd(vieVar.size() << 1);
            s5eVar.zzd = vieVar;
        }
        Charset charset = cje.a;
        int size = arrayList.size();
        if (vieVar instanceof ArrayList) {
            ((ArrayList) vieVar).ensureCapacity(vieVar.size() + size);
        } else if (vieVar instanceof jqe) {
            jqe jqeVar = (jqe) vieVar;
            int i = jqeVar.c + size;
            int length = jqeVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    jqeVar.b = Arrays.copyOf(jqeVar.b, length);
                } else {
                    jqeVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = vieVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String n = jo4.n(vieVar.size() - size2, "Element at index ", " is null.");
                int size4 = vieVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        vieVar.remove(size4);
                    } else {
                        bbd.f(n);
                        return;
                    }
                }
            } else {
                vieVar.add(obj);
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
                    return new zfe(zzb);
                }
                return new s5e();
            }
            return new pqe(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", e5e.class});
        }
        return (byte) 1;
    }
}
