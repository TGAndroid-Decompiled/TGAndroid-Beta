package defpackage;

import java.util.List;
public abstract class cye {
    public static void a(kjb kjbVar, int i, ru2 ru2Var) {
        long u = kjbVar.u(i);
        List w = kjbVar.w(u);
        if (!w.isEmpty()) {
            if (i != kjbVar.y() - 1) {
                long u2 = kjbVar.u(i + 1) - kjbVar.u(i);
                if (u2 > 0) {
                    ru2Var.accept(new v53(u, u2, w));
                    return;
                }
                return;
            }
            qmb.c();
        }
    }

    public static void b(defpackage.kjb r12, defpackage.tjb r13, defpackage.ru2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cye.b(kjb, tjb, ru2):void");
    }
}
