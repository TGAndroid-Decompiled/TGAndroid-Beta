package defpackage;
public abstract class lud {
    public static final Object a(ae3[] ae3VarArr, oib oibVar) {
        if (ae3VarArr.length == 0) {
            return g34.a;
        }
        yc0 yc0Var = new yc0(ae3VarArr);
        xa1 xa1Var = new xa1(1, use.a(oibVar));
        xa1Var.s();
        int length = ae3VarArr.length;
        wc0[] wc0VarArr = new wc0[length];
        for (int i = 0; i < length; i++) {
            ae3 ae3Var = ae3VarArr[i];
            ae3Var.start();
            wc0 wc0Var = new wc0(yc0Var, xa1Var);
            wc0Var.f = dte.c(ae3Var, true, wc0Var);
            wc0VarArr[i] = wc0Var;
        }
        xc0 xc0Var = new xc0(wc0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            wc0 wc0Var2 = wc0VarArr[i2];
            wc0Var2.getClass();
            ex.a.putObjectVolatile(wc0Var2, wc0.n, xc0Var);
        }
        if (!(xa1Var.r() instanceof no7)) {
            xc0Var.b();
        } else {
            xa1Var.v(xc0Var);
        }
        return xa1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.jx2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lud.b(java.util.Collection, jx2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.fw5[] r6, defpackage.jx2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lud.c(fw5[], jx2):java.lang.Object");
    }
}
