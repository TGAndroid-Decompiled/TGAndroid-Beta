package defpackage;
public abstract class u0e {
    public static final Object a(rf3[] rf3VarArr, hnb hnbVar) {
        if (rf3VarArr.length == 0) {
            return b54.a;
        }
        wd0 wd0Var = new wd0(rf3VarArr);
        wb1 wb1Var = new wb1(1, hye.a(hnbVar));
        wb1Var.s();
        int length = rf3VarArr.length;
        ud0[] ud0VarArr = new ud0[length];
        for (int i = 0; i < length; i++) {
            rf3 rf3Var = rf3VarArr[i];
            rf3Var.start();
            ud0 ud0Var = new ud0(wd0Var, wb1Var);
            ud0Var.f = tye.c(rf3Var, true, ud0Var);
            ud0VarArr[i] = ud0Var;
        }
        vd0 vd0Var = new vd0(ud0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            ud0 ud0Var2 = ud0VarArr[i2];
            ud0Var2.getClass();
            rx.a.putObjectVolatile(ud0Var2, ud0.n, vd0Var);
        }
        if (!(wb1Var.r() instanceof at7)) {
            vd0Var.b();
        } else {
            wb1Var.v(vd0Var);
        }
        return wb1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.xy2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u0e.b(java.util.Collection, xy2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.mz5[] r6, defpackage.xy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u0e.c(mz5[], xy2):java.lang.Object");
    }
}
