package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class q5e extends vhe {
    private static final q5e zzb;
    private tie zzd = hqe.e;

    static {
        q5e q5eVar = new q5e();
        zzb = q5eVar;
        vhe.k(q5e.class, q5eVar);
    }

    public static j5e n() {
        return (j5e) zzb.f();
    }

    public static void o(q5e q5eVar, ArrayList arrayList) {
        tie tieVar = q5eVar.zzd;
        if (!((v7e) tieVar).a) {
            tieVar = tieVar.zzd(tieVar.size() << 1);
            q5eVar.zzd = tieVar;
        }
        Charset charset = aje.a;
        int size = arrayList.size();
        if (tieVar instanceof ArrayList) {
            ((ArrayList) tieVar).ensureCapacity(tieVar.size() + size);
        } else if (tieVar instanceof hqe) {
            hqe hqeVar = (hqe) tieVar;
            int i = hqeVar.c + size;
            int length = hqeVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    hqeVar.b = Arrays.copyOf(hqeVar.b, length);
                } else {
                    hqeVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = tieVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String n = jo4.n(tieVar.size() - size2, "Element at index ", " is null.");
                int size4 = tieVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        tieVar.remove(size4);
                    } else {
                        zad.f(n);
                        return;
                    }
                }
            } else {
                tieVar.add(obj);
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
                    return new xfe(zzb);
                }
                return new q5e();
            }
            return new nqe(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", c5e.class});
        }
        return (byte) 1;
    }
}
