package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class v2e extends afe {
    private static final v2e zzb;
    private yfe zzd = lne.e;

    static {
        v2e v2eVar = new v2e();
        zzb = v2eVar;
        afe.k(v2e.class, v2eVar);
    }

    public static o2e n() {
        return (o2e) zzb.f();
    }

    public static void o(v2e v2eVar, ArrayList arrayList) {
        yfe yfeVar = v2eVar.zzd;
        if (!((a5e) yfeVar).a) {
            yfeVar = yfeVar.zzd(yfeVar.size() << 1);
            v2eVar.zzd = yfeVar;
        }
        Charset charset = fge.a;
        int size = arrayList.size();
        if (yfeVar instanceof ArrayList) {
            ((ArrayList) yfeVar).ensureCapacity(yfeVar.size() + size);
        } else if (yfeVar instanceof lne) {
            lne lneVar = (lne) yfeVar;
            int i = lneVar.c + size;
            int length = lneVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    lneVar.b = Arrays.copyOf(lneVar.b, length);
                } else {
                    lneVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = yfeVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String o = tg4.o(yfeVar.size() - size2, "Element at index ", " is null.");
                int size4 = yfeVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        yfeVar.remove(size4);
                    } else {
                        b8d.i(o);
                        return;
                    }
                }
            } else {
                yfeVar.add(obj);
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
                    return new cde(zzb);
                }
                return new v2e();
            }
            return new rne(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", h2e.class});
        }
        return (byte) 1;
    }
}
