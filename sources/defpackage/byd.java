package defpackage;
public abstract class byd {
    public static final Object a(ye3[] ye3VarArr, xkb xkbVar) {
        if (ye3VarArr.length == 0) {
            return f44.a;
        }
        id0 id0Var = new id0(ye3VarArr);
        jb1 jb1Var = new jb1(1, pve.a(xkbVar));
        jb1Var.s();
        int length = ye3VarArr.length;
        gd0[] gd0VarArr = new gd0[length];
        for (int i = 0; i < length; i++) {
            ye3 ye3Var = ye3VarArr[i];
            ye3Var.start();
            gd0 gd0Var = new gd0(id0Var, jb1Var);
            gd0Var.f = bwe.c(ye3Var, true, gd0Var);
            gd0VarArr[i] = gd0Var;
        }
        hd0 hd0Var = new hd0(gd0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            gd0 gd0Var2 = gd0VarArr[i2];
            gd0Var2.getClass();
            dx.a.putObjectVolatile(gd0Var2, gd0.n, hd0Var);
        }
        if (!(jb1Var.r() instanceof tq7)) {
            hd0Var.b();
        } else {
            jb1Var.v(hd0Var);
        }
        return jb1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.ey2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.byd.b(java.util.Collection, ey2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.gy5[] r6, defpackage.ey2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.byd.c(gy5[], ey2):java.lang.Object");
    }
}
