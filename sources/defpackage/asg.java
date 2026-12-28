package defpackage;

import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
public final class asg extends g4h {
    private static final asg zzb;
    private e5h zzd = qch.e;

    static {
        asg asgVar = new asg();
        zzb = asgVar;
        g4h.k(asg.class, asgVar);
    }

    public static trg n() {
        return (trg) zzb.f();
    }

    public static void o(asg asgVar, ArrayList arrayList) {
        e5h e5hVar = asgVar.zzd;
        if (!((fug) e5hVar).a) {
            e5hVar = e5hVar.zzd(e5hVar.size() << 1);
            asgVar.zzd = e5hVar;
        }
        Charset charset = l5h.a;
        int size = arrayList.size();
        if (e5hVar instanceof ArrayList) {
            ((ArrayList) e5hVar).ensureCapacity(e5hVar.size() + size);
        } else if (e5hVar instanceof qch) {
            qch qchVar = (qch) e5hVar;
            int i = qchVar.c + size;
            int length = qchVar.b.length;
            if (i > length) {
                if (length != 0) {
                    while (length < i) {
                        length = Math.max(((length * 3) / 2) + 1, 10);
                    }
                    qchVar.b = Arrays.copyOf(qchVar.b, length);
                } else {
                    qchVar.b = new Object[Math.max(i, 10)];
                }
            }
        }
        int size2 = e5hVar.size();
        int size3 = arrayList.size();
        for (int i2 = 0; i2 < size3; i2++) {
            Object obj = arrayList.get(i2);
            if (obj == null) {
                String p = rh4.p(e5hVar.size() - size2, "Element at index ", " is null.");
                int size4 = e5hVar.size();
                while (true) {
                    size4--;
                    if (size4 >= size2) {
                        e5hVar.remove(size4);
                    } else {
                        i1g.h(p);
                        return;
                    }
                }
            } else {
                e5hVar.add(obj);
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
                    return new i2h(zzb);
                }
                return new asg();
            }
            return new wch(zzb, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zzd", mrg.class});
        }
        return (byte) 1;
    }
}
