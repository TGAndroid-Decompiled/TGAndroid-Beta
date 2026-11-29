package defpackage;
public abstract class uvd {
    public static final Object a(bf3[] bf3VarArr, yib yibVar) {
        if (bf3VarArr.length == 0) {
            return c44.a;
        }
        yd0 yd0Var = new yd0(bf3VarArr);
        xb1 xb1Var = new xb1(1, hte.a(yibVar));
        xb1Var.s();
        int length = bf3VarArr.length;
        wd0[] wd0VarArr = new wd0[length];
        for (int i = 0; i < length; i++) {
            bf3 bf3Var = bf3VarArr[i];
            bf3Var.start();
            wd0 wd0Var = new wd0(yd0Var, xb1Var);
            wd0Var.f = qte.c(bf3Var, true, wd0Var);
            wd0VarArr[i] = wd0Var;
        }
        xd0 xd0Var = new xd0(wd0VarArr);
        for (int i2 = 0; i2 < length; i2++) {
            wd0 wd0Var2 = wd0VarArr[i2];
            wd0Var2.getClass();
            fy.a.putObjectVolatile(wd0Var2, wd0.n, xd0Var);
        }
        if (!(xb1Var.r() instanceof xo7)) {
            xd0Var.b();
        } else {
            xb1Var.v(xd0Var);
        }
        return xb1Var.q();
    }

    public static final java.lang.Object b(java.util.Collection r4, defpackage.gy2 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uvd.b(java.util.Collection, gy2):java.lang.Object");
    }

    public static final java.lang.Object c(defpackage.ax5[] r6, defpackage.gy2 r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uvd.c(ax5[], gy2):java.lang.Object");
    }
}
