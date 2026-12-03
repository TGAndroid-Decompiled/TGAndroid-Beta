package defpackage;
public abstract class ezd {
    public static final Object a(sf3[] sf3VarArr, ulb ulbVar) {
        if (sf3VarArr.length == 0) {
            return b54.a;
        }
        wd0 wd0Var = new wd0(sf3VarArr);
        wb1 wb1Var = new wb1(1, qwe.a(ulbVar));
        wb1Var.s();
        int length = sf3VarArr.length;
        ud0[] ud0VarArr = new ud0[length];
        for (int i = 0; i < length; i++) {
            sf3 sf3Var = sf3VarArr[i];
            sf3Var.start();
            ud0 ud0Var = new ud0(wd0Var, wb1Var);
            ud0Var.f = cxe.c(sf3Var, true, ud0Var);
            ud0VarArr[i] = ud0Var;
        }
        vd0 vd0Var = new vd0(ud0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            ud0 ud0Var2 = ud0VarArr[i2];
            ud0Var2.getClass();
            rx.a.putObjectVolatile(ud0Var2, ud0.n, vd0Var);
        }
        if (!(wb1Var.r() instanceof nr7)) {
            vd0Var.b();
        } else {
            wb1Var.v(vd0Var);
        }
        return wb1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.yy2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ezd.b(java.util.Collection, yy2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.cz5[] r6, defpackage.yy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ezd.c(cz5[], yy2):java.lang.Object");
    }
}
