package defpackage;
public abstract class i2h {
    public static final Object a(mf3[] mf3VarArr, ajb ajbVar) {
        if (mf3VarArr.length == 0) {
            return f44.a;
        }
        se0 se0Var = new se0(mf3VarArr);
        xb1 xb1Var = new xb1(1, c1i.a(ajbVar));
        xb1Var.s();
        int length = mf3VarArr.length;
        qe0[] qe0VarArr = new qe0[length];
        for (int i = 0; i < length; i++) {
            mf3 mf3Var = mf3VarArr[i];
            mf3Var.start();
            qe0 qe0Var = new qe0(se0Var, xb1Var);
            qe0Var.f = s1i.c(mf3Var, true, qe0Var);
            qe0VarArr[i] = qe0Var;
        }
        re0 re0Var = new re0(qe0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            qe0 qe0Var2 = qe0VarArr[i2];
            qe0Var2.getClass();
            jy.a.putObjectVolatile(qe0Var2, qe0.n, re0Var);
        }
        if (!(xb1Var.r() instanceof es7)) {
            re0Var.b();
        } else {
            xb1Var.v(re0Var);
        }
        return xb1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.ix2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i2h.b(java.util.Collection, ix2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.xy5[] r6, defpackage.ix2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i2h.c(xy5[], ix2):java.lang.Object");
    }
}
