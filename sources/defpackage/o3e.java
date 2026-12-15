package defpackage;
public abstract class o3e {
    public static final Object a(ng3[] ng3VarArr, dqb dqbVar) {
        if (ng3VarArr.length == 0) {
            return y54.a;
        }
        he0 he0Var = new he0(ng3VarArr);
        jc1 jc1Var = new jc1(1, f1f.a(dqbVar));
        jc1Var.s();
        int length = ng3VarArr.length;
        fe0[] fe0VarArr = new fe0[length];
        for (int i = 0; i < length; i++) {
            ng3 ng3Var = ng3VarArr[i];
            ng3Var.start();
            fe0 fe0Var = new fe0(he0Var, jc1Var);
            fe0Var.f = u1f.c(ng3Var, true, fe0Var);
            fe0VarArr[i] = fe0Var;
        }
        ge0 ge0Var = new ge0(fe0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            fe0 fe0Var2 = fe0VarArr[i2];
            fe0Var2.getClass();
            cy.a.putObjectVolatile(fe0Var2, fe0.n, ge0Var);
        }
        if (!(jc1Var.r() instanceof av7)) {
            ge0Var.b();
        } else {
            jc1Var.v(ge0Var);
        }
        return jc1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.rz2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o3e.b(java.util.Collection, rz2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.s16[] r6, defpackage.rz2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o3e.c(s16[], rz2):java.lang.Object");
    }
}
