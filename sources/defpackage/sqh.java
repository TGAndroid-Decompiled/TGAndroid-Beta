package defpackage;

import java.util.List;
public abstract class sqh {
    public static void a(nmb nmbVar, int i, nv2 nv2Var) {
        long G = nmbVar.G(i);
        List S = nmbVar.S(G);
        if (!S.isEmpty()) {
            if (i != nmbVar.n0() - 1) {
                long G2 = nmbVar.G(i + 1) - nmbVar.G(i);
                if (G2 > 0) {
                    nv2Var.accept(new m63(G, G2, S));
                    return;
                }
                return;
            }
            vce.a();
        }
    }

    public static void b(defpackage.nmb r12, defpackage.wmb r13, defpackage.nv2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sqh.b(nmb, wmb, nv2):void");
    }
}
