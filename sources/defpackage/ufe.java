package defpackage;
public abstract class ufe {
    public static final Object a(ek3[] ek3VarArr, bzb bzbVar) {
        if (ek3VarArr.length == 0) {
            return w94.a;
        }
        sf0 sf0Var = new sf0(ek3VarArr);
        xd1 xd1Var = new xd1(1, fdf.a(bzbVar));
        xd1Var.s();
        int length = ek3VarArr.length;
        qf0[] qf0VarArr = new qf0[length];
        for (int i = 0; i < length; i++) {
            ek3 ek3Var = ek3VarArr[i];
            ek3Var.start();
            qf0 qf0Var = new qf0(sf0Var, xd1Var);
            qf0Var.f = ief.c(ek3Var, true, qf0Var);
            qf0VarArr[i] = qf0Var;
        }
        rf0 rf0Var = new rf0(qf0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            qf0 qf0Var2 = qf0VarArr[i2];
            qf0Var2.getClass();
            ez.a.putObjectVolatile(qf0Var2, qf0.n, rf0Var);
        }
        if (!(xd1Var.r() instanceof d28)) {
            rf0Var.b();
        } else {
            xd1Var.v(rf0Var);
        }
        return xd1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.w13 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ufe.b(java.util.Collection, w13):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.e86[] r6, defpackage.w13 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ufe.c(e86[], w13):java.lang.Object");
    }
}
