package defpackage;

import java.util.List;
public abstract class r0f {
    public static void a(rlb rlbVar, int i, kv2 kv2Var) {
        long k = rlbVar.k(i);
        List p = rlbVar.p(k);
        if (!p.isEmpty()) {
            if (i != rlbVar.y() - 1) {
                long k2 = rlbVar.k(i + 1) - rlbVar.k(i);
                if (k2 > 0) {
                    kv2Var.accept(new o63(k, k2, p));
                    return;
                }
                return;
            }
            xob.b();
        }
    }

    public static void b(defpackage.rlb r12, defpackage.amb r13, defpackage.kv2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r0f.b(rlb, amb, kv2):void");
    }
}
