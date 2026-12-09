package defpackage;

import java.util.List;
public abstract class t1f {
    public static void a(vmb vmbVar, int i, uv2 uv2Var) {
        long i2 = vmbVar.i(i);
        List m = vmbVar.m(i2);
        if (!m.isEmpty()) {
            if (i != vmbVar.q() - 1) {
                long i3 = vmbVar.i(i + 1) - vmbVar.i(i);
                if (i3 > 0) {
                    uv2Var.accept(new y63(i2, i3, m));
                    return;
                }
                return;
            }
            bqb.b();
        }
    }

    public static void b(defpackage.vmb r12, defpackage.enb r13, defpackage.uv2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t1f.b(vmb, enb, uv2):void");
    }
}
