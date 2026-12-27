package defpackage;
public abstract class j0g {
    public static final Object a(xj3[] xj3VarArr, b0c b0cVar) {
        if (xj3VarArr.length == 0) {
            return s94.a;
        }
        qf0 qf0Var = new qf0(xj3VarArr);
        td1 td1Var = new td1(1, uxg.a(b0cVar));
        td1Var.s();
        int length = xj3VarArr.length;
        of0[] of0VarArr = new of0[length];
        for (int i = 0; i < length; i++) {
            xj3 xj3Var = xj3VarArr[i];
            xj3Var.start();
            of0 of0Var = new of0(qf0Var, td1Var);
            of0Var.f = xyg.c(xj3Var, true, of0Var);
            of0VarArr[i] = of0Var;
        }
        pf0 pf0Var = new pf0(of0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            of0 of0Var2 = of0VarArr[i2];
            of0Var2.getClass();
            cz.a.putObjectVolatile(of0Var2, of0.n, pf0Var);
        }
        if (!(td1Var.r() instanceof l28)) {
            pf0Var.b();
        } else {
            td1Var.v(pf0Var);
        }
        return td1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.q13 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j0g.b(java.util.Collection, q13):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.z76[] r6, defpackage.q13 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j0g.c(z76[], q13):java.lang.Object");
    }
}
