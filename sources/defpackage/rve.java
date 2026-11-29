package defpackage;

import java.util.List;
public abstract class rve {
    public static void a(ihb ihbVar, int i, tu2 tu2Var) {
        long i2 = ihbVar.i(i);
        List m = ihbVar.m(i2);
        if (!m.isEmpty()) {
            if (i != ihbVar.q() - 1) {
                long i3 = ihbVar.i(i + 1) - ihbVar.i(i);
                if (i3 > 0) {
                    tu2Var.accept(new w53(i2, i3, m));
                    return;
                }
                return;
            }
            okb.c();
        }
    }

    public static void b(defpackage.ihb r12, defpackage.rhb r13, defpackage.tu2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rve.b(ihb, rhb, tu2):void");
    }
}
