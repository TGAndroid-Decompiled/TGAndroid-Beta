package defpackage;

import java.util.List;
public abstract class jef {
    public static void a(owb owbVar, int i, kx2 kx2Var) {
        long d = owbVar.d(i);
        List h = owbVar.h(d);
        if (!h.isEmpty()) {
            if (i != owbVar.l() - 1) {
                long d2 = owbVar.d(i + 1) - owbVar.d(i);
                if (d2 > 0) {
                    kx2Var.accept(new n83(d, d2, h));
                    return;
                }
                return;
            }
            wzb.a();
        }
    }

    public static void b(defpackage.owb r12, defpackage.xwb r13, defpackage.kx2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jef.b(owb, xwb, kx2):void");
    }
}
