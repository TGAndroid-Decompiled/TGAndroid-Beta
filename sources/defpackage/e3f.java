package defpackage;

import java.util.List;
public abstract class e3f {
    public static void a(cob cobVar, int i, ew2 ew2Var) {
        long d = cobVar.d(i);
        List g = cobVar.g(d);
        if (!g.isEmpty()) {
            if (i != cobVar.h() - 1) {
                long d2 = cobVar.d(i + 1) - cobVar.d(i);
                if (d2 > 0) {
                    ew2Var.accept(new k73(d, d2, g));
                    return;
                }
                return;
            }
            irb.a();
        }
    }

    public static void b(defpackage.cob r12, defpackage.lob r13, defpackage.ew2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e3f.b(cob, lob, ew2):void");
    }
}
