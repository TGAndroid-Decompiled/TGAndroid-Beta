package defpackage;
public abstract class bxd {
    public static final Object a(de3[] de3VarArr, vjb vjbVar) {
        if (de3VarArr.length == 0) {
            return j34.a;
        }
        yc0 yc0Var = new yc0(de3VarArr);
        xa1 xa1Var = new xa1(1, pue.a(vjbVar));
        xa1Var.s();
        int length = de3VarArr.length;
        wc0[] wc0VarArr = new wc0[length];
        for (int i = 0; i < length; i++) {
            de3 de3Var = de3VarArr[i];
            de3Var.start();
            wc0 wc0Var = new wc0(yc0Var, xa1Var);
            wc0Var.f = yue.c(de3Var, true, wc0Var);
            wc0VarArr[i] = wc0Var;
        }
        xc0 xc0Var = new xc0(wc0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            wc0 wc0Var2 = wc0VarArr[i2];
            wc0Var2.getClass();
            ex.a.putObjectVolatile(wc0Var2, wc0.n, xc0Var);
        }
        if (!(xa1Var.r() instanceof up7)) {
            xc0Var.b();
        } else {
            xa1Var.v(xc0Var);
        }
        return xa1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.lx2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bxd.b(java.util.Collection, lx2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.ix5[] r6, defpackage.lx2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bxd.c(ix5[], lx2):java.lang.Object");
    }
}
