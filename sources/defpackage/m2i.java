package defpackage;

import java.util.List;
public abstract class m2i {
    public static void a(khb khbVar, int i, zt2 zt2Var) {
        long F = khbVar.F(i);
        List Z = khbVar.Z(F);
        if (!Z.isEmpty()) {
            if (i != khbVar.y0() - 1) {
                long F2 = khbVar.F(i + 1) - khbVar.F(i);
                if (F2 > 0) {
                    zt2Var.accept(new y43(F, F2, Z));
                    return;
                }
                return;
            }
            une.a();
        }
    }

    public static void b(defpackage.khb r12, defpackage.thb r13, defpackage.zt2 r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m2i.b(khb, thb, zt2):void");
    }
}
