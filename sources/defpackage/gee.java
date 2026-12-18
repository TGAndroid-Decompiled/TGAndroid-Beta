package defpackage;
public abstract class gee {
    public static final Object a(bj3[] bj3VarArr, gyb gybVar) {
        if (bj3VarArr.length == 0) {
            return r84.a;
        }
        se0 se0Var = new se0(bj3VarArr);
        ad1 ad1Var = new ad1(1, wbf.a(gybVar));
        ad1Var.s();
        int length = bj3VarArr.length;
        qe0[] qe0VarArr = new qe0[length];
        for (int i = 0; i < length; i++) {
            bj3 bj3Var = bj3VarArr[i];
            bj3Var.start();
            qe0 qe0Var = new qe0(se0Var, ad1Var);
            qe0Var.f = ddf.c(bj3Var, true, qe0Var);
            qe0VarArr[i] = qe0Var;
        }
        re0 re0Var = new re0(qe0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            qe0 qe0Var2 = qe0VarArr[i2];
            qe0Var2.getClass();
            ey.a.putObjectVolatile(qe0Var2, qe0.n, re0Var);
        }
        if (!(ad1Var.r() instanceof c18)) {
            re0Var.b();
        } else {
            ad1Var.v(re0Var);
        }
        return ad1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.w03 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gee.b(java.util.Collection, w03):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.z66[] r6, defpackage.w03 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gee.c(z66[], w03):java.lang.Object");
    }
}
