package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class t1g extends ydg {
    private static final t1g zzb;
    private weg zzd = jmg.e;

    static {
        t1g t1gVar = new t1g();
        zzb = t1gVar;
        ydg.k(t1g.class, t1gVar);
    }

    public static m1g n() {
        return (m1g) zzb.f();
    }

    public static void o(t1g t1gVar, ArrayList arrayList) {
        weg wegVar = t1gVar.zzd;
        if (!((y3g) wegVar).a) {
            wegVar = wegVar.zzd(wegVar.size() << 1);
            t1gVar.zzd = wegVar;
        }
        Charset charset = dfg.a;
        int size = arrayList.size();
        if (wegVar instanceof ArrayList) {
            ((ArrayList) wegVar).ensureCapacity(wegVar.size() + size);
        } else if (wegVar instanceof jmg) {
            jmg jmgVar = (jmg) wegVar;
            int i = jmgVar.c + size;
            int length = jmgVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    jmgVar.b = Arrays.copyOf(jmgVar.b, length);
                } else {
                    jmgVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = wegVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String p = kl4.p(wegVar.size() - size2, "Element at index ", " is null.");
                int size4 = wegVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        wegVar.remove(size4);
                    } else {
                        yaf.i(p);
                        return;
                    }
                }
            } else {
                wegVar.add(obj);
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
                    return new acg(zzb);
                }
                return new t1g();
            }
            return new pmg(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", f1g.class});
        }
        return (byte) 1;
    }
}
