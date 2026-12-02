package defpackage;

import java.util.List;
public abstract class bze {
    public static void a(ekb ekbVar, int i, kv2 kv2Var) {
        long d = ekbVar.d(i);
        List f = ekbVar.f(d);
        if (!f.isEmpty()) {
            if (i != ekbVar.g() - 1) {
                long d2 = ekbVar.d(i + 1) - ekbVar.d(i);
                if (d2 > 0) {
                    kv2Var.accept(new o63(d, d2, f));
                    return;
                }
                return;
            }
            knb.c();
        }
    }

    public static void b(defpackage.ekb r12, defpackage.nkb r13, defpackage.kv2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bze.b(ekb, nkb, kv2):void");
    }
}
