package defpackage;

import java.util.List;
public abstract class k1f {
    public static void a(rmb rmbVar, int i, sv2 sv2Var) {
        long i2 = rmbVar.i(i);
        List n = rmbVar.n(i2);
        if (!n.isEmpty()) {
            if (i != rmbVar.s() - 1) {
                long i3 = rmbVar.i(i + 1) - rmbVar.i(i);
                if (i3 > 0) {
                    sv2Var.accept(new w63(i2, i3, n));
                    return;
                }
                return;
            }
            xpb.b();
        }
    }

    public static void b(defpackage.rmb r12, defpackage.anb r13, defpackage.sv2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k1f.b(rmb, anb, sv2):void");
    }
}
