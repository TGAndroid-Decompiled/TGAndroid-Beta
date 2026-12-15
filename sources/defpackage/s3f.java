package defpackage;

import java.util.List;
public abstract class s3f {
    public static void a(oob oobVar, int i, ew2 ew2Var) {
        long d = oobVar.d(i);
        List g = oobVar.g(d);
        if (!g.isEmpty()) {
            if (i != oobVar.h() - 1) {
                long d2 = oobVar.d(i + 1) - oobVar.d(i);
                if (d2 > 0) {
                    ew2Var.accept(new k73(d, d2, g));
                    return;
                }
                return;
            }
            vrb.a();
        }
    }

    public static void b(defpackage.oob r12, defpackage.xob r13, defpackage.ew2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s3f.b(oob, xob, ew2):void");
    }
}
