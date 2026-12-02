package defpackage;
public abstract class fzd {
    public static final Object a(rf3[] rf3VarArr, ulb ulbVar) {
        if (rf3VarArr.length == 0) {
            return a54.a;
        }
        vd0 vd0Var = new vd0(rf3VarArr);
        vb1 vb1Var = new vb1(1, rwe.a(ulbVar));
        vb1Var.s();
        int length = rf3VarArr.length;
        td0[] td0VarArr = new td0[length];
        for (int i = 0; i < length; i++) {
            rf3 rf3Var = rf3VarArr[i];
            rf3Var.start();
            td0 td0Var = new td0(vd0Var, vb1Var);
            td0Var.f = dxe.c(rf3Var, true, td0Var);
            td0VarArr[i] = td0Var;
        }
        ud0 ud0Var = new ud0(td0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            td0 td0Var2 = td0VarArr[i2];
            td0Var2.getClass();
            qx.a.putObjectVolatile(td0Var2, td0.n, ud0Var);
        }
        if (!(vb1Var.r() instanceof nr7)) {
            ud0Var.b();
        } else {
            vb1Var.v(ud0Var);
        }
        return vb1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.xy2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fzd.b(java.util.Collection, xy2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.bz5[] r6, defpackage.xy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fzd.c(bz5[], xy2):java.lang.Object");
    }
}
