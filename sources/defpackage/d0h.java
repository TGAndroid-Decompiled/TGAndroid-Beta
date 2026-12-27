package defpackage;

import java.util.List;
public abstract class d0h {
    public static void a(jyb jybVar, int i, fy2 fy2Var) {
        long u = jybVar.u(i);
        List C = jybVar.C(u);
        if (!C.isEmpty()) {
            if (i != jybVar.Q() - 1) {
                long u2 = jybVar.u(i + 1) - jybVar.u(i);
                if (u2 > 0) {
                    fy2Var.accept(new i93(u, u2, C));
                    return;
                }
                return;
            }
            dld.a();
        }
    }

    public static void b(defpackage.jyb r12, defpackage.tyb r13, defpackage.fy2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d0h.b(jyb, tyb, fy2):void");
    }
}
