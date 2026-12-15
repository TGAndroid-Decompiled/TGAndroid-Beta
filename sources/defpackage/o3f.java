package defpackage;

import java.util.List;
public abstract class o3f {
    public static void a(job jobVar, int i, ew2 ew2Var) {
        long d = jobVar.d(i);
        List g = jobVar.g(d);
        if (!g.isEmpty()) {
            if (i != jobVar.h() - 1) {
                long d2 = jobVar.d(i + 1) - jobVar.d(i);
                if (d2 > 0) {
                    ew2Var.accept(new k73(d, d2, g));
                    return;
                }
                return;
            }
            prb.a();
        }
    }

    public static void b(defpackage.job r12, defpackage.sob r13, defpackage.ew2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o3f.b(job, sob, ew2):void");
    }
}
