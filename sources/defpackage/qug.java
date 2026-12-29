package defpackage;
public abstract class qug {
    public static final Object a(dh3[] dh3VarArr, lqb lqbVar) {
        if (dh3VarArr.length == 0) {
            return d64.a;
        }
        xe0 xe0Var = new xe0(dh3VarArr);
        mc1 mc1Var = new mc1(1, ish.a(lqbVar));
        mc1Var.s();
        int length = dh3VarArr.length;
        ve0[] ve0VarArr = new ve0[length];
        for (int i = 0; i < length; i++) {
            dh3 dh3Var = dh3VarArr[i];
            dh3Var.start();
            ve0 ve0Var = new ve0(xe0Var, mc1Var);
            ve0Var.f = mth.c(dh3Var, true, ve0Var);
            ve0VarArr[i] = ve0Var;
        }
        we0 we0Var = new we0(ve0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            ve0 ve0Var2 = ve0VarArr[i2];
            ve0Var2.getClass();
            ny.a.putObjectVolatile(ve0Var2, ve0.n, we0Var);
        }
        if (!(mc1Var.r() instanceof mw7)) {
            we0Var.b();
        } else {
            mc1Var.v(we0Var);
        }
        return mc1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.xy2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qug.b(java.util.Collection, xy2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.i26[] r6, defpackage.xy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qug.c(i26[], xy2):java.lang.Object");
    }
}
