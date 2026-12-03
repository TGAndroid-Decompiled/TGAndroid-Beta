package defpackage;

import java.util.List;
public abstract class aze {
    public static void a(dkb dkbVar, int i, kv2 kv2Var) {
        long d = dkbVar.d(i);
        List f = dkbVar.f(d);
        if (!f.isEmpty()) {
            if (i != dkbVar.g() - 1) {
                long d2 = dkbVar.d(i + 1) - dkbVar.d(i);
                if (d2 > 0) {
                    kv2Var.accept(new o63(d, d2, f));
                    return;
                }
                return;
            }
            jnb.c();
        }
    }

    public static void b(defpackage.dkb r12, defpackage.mkb r13, defpackage.kv2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aze.b(dkb, mkb, kv2):void");
    }
}
