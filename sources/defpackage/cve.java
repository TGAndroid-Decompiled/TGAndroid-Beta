package defpackage;

import java.util.List;
public abstract class cve {
    public static void a(ygb ygbVar, int i, xt2 xt2Var) {
        long i2 = ygbVar.i(i);
        List l = ygbVar.l(i2);
        if (!l.isEmpty()) {
            if (i != ygbVar.q() - 1) {
                long i3 = ygbVar.i(i + 1) - ygbVar.i(i);
                if (i3 > 0) {
                    xt2Var.accept(new y43(i2, i3, l));
                    return;
                }
                return;
            }
            wtb.g();
        }
    }

    public static void b(defpackage.ygb r12, defpackage.hhb r13, defpackage.xt2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cve.b(ygb, hhb, xt2):void");
    }
}
