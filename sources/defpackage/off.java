package defpackage;

import java.util.List;
public abstract class off {
    public static void a(kxb kxbVar, int i, ly2 ly2Var) {
        long j = kxbVar.j(i);
        List p = kxbVar.p(j);
        if (!p.isEmpty()) {
            if (i != kxbVar.q() - 1) {
                long j2 = kxbVar.j(i + 1) - kxbVar.j(i);
                if (j2 > 0) {
                    ly2Var.accept(new p93(j, j2, p));
                    return;
                }
                return;
            }
            qac.e();
        }
    }

    public static void b(defpackage.kxb r12, defpackage.txb r13, defpackage.ly2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.off.b(kxb, txb, ly2):void");
    }
}
