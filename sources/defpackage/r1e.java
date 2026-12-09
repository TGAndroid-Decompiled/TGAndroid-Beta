package defpackage;
public abstract class r1e {
    public static final Object a(bg3[] bg3VarArr, lob lobVar) {
        if (bg3VarArr.length == 0) {
            return j54.a;
        }
        ge0 ge0Var = new ge0(bg3VarArr);
        gc1 gc1Var = new gc1(1, ize.a(lobVar));
        gc1Var.s();
        int length = bg3VarArr.length;
        ee0[] ee0VarArr = new ee0[length];
        for (int i = 0; i < length; i++) {
            bg3 bg3Var = bg3VarArr[i];
            bg3Var.start();
            ee0 ee0Var = new ee0(ge0Var, gc1Var);
            ee0Var.f = wze.c(bg3Var, true, ee0Var);
            ee0VarArr[i] = ee0Var;
        }
        fe0 fe0Var = new fe0(ee0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            ee0 ee0Var2 = ee0VarArr[i2];
            ee0Var2.getClass();
            cy.a.putObjectVolatile(ee0Var2, ee0.n, fe0Var);
        }
        if (!(gc1Var.r() instanceof mu7)) {
            fe0Var.b();
        } else {
            gc1Var.v(fe0Var);
        }
        return gc1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.hz2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1e.b(java.util.Collection, hz2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.v06[] r6, defpackage.hz2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.r1e.c(v06[], hz2):java.lang.Object");
    }
}
