package defpackage;
public abstract class ezd {
    public static final Object a(rf3[] rf3VarArr, tlb tlbVar) {
        if (rf3VarArr.length == 0) {
            return a54.a;
        }
        vd0 vd0Var = new vd0(rf3VarArr);
        vb1 vb1Var = new vb1(1, qwe.a(tlbVar));
        vb1Var.s();
        int length = rf3VarArr.length;
        td0[] td0VarArr = new td0[length];
        for (int i = 0; i < length; i++) {
            rf3 rf3Var = rf3VarArr[i];
            rf3Var.start();
            td0 td0Var = new td0(vd0Var, vb1Var);
            td0Var.f = cxe.c(rf3Var, true, td0Var);
            td0VarArr[i] = td0Var;
        }
        ud0 ud0Var = new ud0(td0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            td0 td0Var2 = td0VarArr[i2];
            td0Var2.getClass();
            qx.a.putObjectVolatile(td0Var2, td0.n, ud0Var);
        }
        if (!(vb1Var.r() instanceof mr7)) {
            ud0Var.b();
        } else {
            vb1Var.v(ud0Var);
        }
        return vb1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.xy2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ezd.b(java.util.Collection, xy2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.az5[] r6, defpackage.xy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ezd.c(az5[], xy2):java.lang.Object");
    }
}
