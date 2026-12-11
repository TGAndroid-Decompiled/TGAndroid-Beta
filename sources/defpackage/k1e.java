package defpackage;
public abstract class k1e {
    public static final Object a(ag3[] ag3VarArr, hob hobVar) {
        if (ag3VarArr.length == 0) {
            return h54.a;
        }
        ge0 ge0Var = new ge0(ag3VarArr);
        gc1 gc1Var = new gc1(1, zye.a(hobVar));
        gc1Var.s();
        int length = ag3VarArr.length;
        ee0[] ee0VarArr = new ee0[length];
        for (int i = 0; i < length; i++) {
            ag3 ag3Var = ag3VarArr[i];
            ag3Var.start();
            ee0 ee0Var = new ee0(ge0Var, gc1Var);
            ee0Var.f = nze.c(ag3Var, true, ee0Var);
            ee0VarArr[i] = ee0Var;
        }
        fe0 fe0Var = new fe0(ee0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            ee0 ee0Var2 = ee0VarArr[i2];
            ee0Var2.getClass();
            ay.a.putObjectVolatile(ee0Var2, ee0.n, fe0Var);
        }
        if (!(gc1Var.r() instanceof au7)) {
            fe0Var.b();
        } else {
            gc1Var.v(fe0Var);
        }
        return gc1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.ez2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k1e.b(java.util.Collection, ez2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.t06[] r6, defpackage.ez2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k1e.c(t06[], ez2):java.lang.Object");
    }
}
