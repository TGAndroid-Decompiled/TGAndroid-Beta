package defpackage;

import java.util.List;
public abstract class kuh {
    public static void a(vob vobVar, int i, ov2 ov2Var) {
        long G = vobVar.G(i);
        List V = vobVar.V(G);
        if (!V.isEmpty()) {
            if (i != vobVar.o0() - 1) {
                long G2 = vobVar.G(i + 1) - vobVar.G(i);
                if (G2 > 0) {
                    ov2Var.accept(new n63(G, G2, V));
                    return;
                }
                return;
            }
            rfe.a();
        }
    }

    public static void b(defpackage.vob r12, defpackage.epb r13, defpackage.ov2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kuh.b(vob, epb, ov2):void");
    }
}
