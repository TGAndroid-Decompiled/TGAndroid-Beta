package defpackage;

import java.util.List;
public abstract class v0f {
    public static void a(zlb zlbVar, int i, ov2 ov2Var) {
        long d = zlbVar.d(i);
        List f = zlbVar.f(d);
        if (!f.isEmpty()) {
            if (i != zlbVar.g() - 1) {
                long d2 = zlbVar.d(i + 1) - zlbVar.d(i);
                if (d2 > 0) {
                    ov2Var.accept(new s63(d, d2, f));
                    return;
                }
                return;
            }
            fpb.b();
        }
    }

    public static void b(defpackage.zlb r12, defpackage.imb r13, defpackage.ov2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v0f.b(zlb, imb, ov2):void");
    }
}
