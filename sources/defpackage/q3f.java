package defpackage;

import java.util.List;
public abstract class q3f {
    public static void a(mob mobVar, int i, ew2 ew2Var) {
        long d = mobVar.d(i);
        List g = mobVar.g(d);
        if (!g.isEmpty()) {
            if (i != mobVar.h() - 1) {
                long d2 = mobVar.d(i + 1) - mobVar.d(i);
                if (d2 > 0) {
                    ew2Var.accept(new k73(d, d2, g));
                    return;
                }
                return;
            }
            trb.a();
        }
    }

    public static void b(defpackage.mob r12, defpackage.vob r13, defpackage.ew2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q3f.b(mob, vob, ew2):void");
    }
}
