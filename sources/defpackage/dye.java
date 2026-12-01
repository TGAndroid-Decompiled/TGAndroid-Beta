package defpackage;

import java.util.List;
public abstract class dye {
    public static void a(ljb ljbVar, int i, ru2 ru2Var) {
        long u = ljbVar.u(i);
        List w = ljbVar.w(u);
        if (!w.isEmpty()) {
            if (i != ljbVar.y() - 1) {
                long u2 = ljbVar.u(i + 1) - ljbVar.u(i);
                if (u2 > 0) {
                    ru2Var.accept(new v53(u, u2, w));
                    return;
                }
                return;
            }
            rmb.c();
        }
    }

    public static void b(defpackage.ljb r12, defpackage.ujb r13, defpackage.ru2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dye.b(ljb, ujb, ru2):void");
    }
}
