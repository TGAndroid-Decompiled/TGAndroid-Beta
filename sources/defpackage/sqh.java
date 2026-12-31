package defpackage;
public abstract class sqh {
    public static final ux2 a(ux2 ux2Var, ux2 ux2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) ux2Var.fold(bool, new gn2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) ux2Var2.fold(bool, new gn2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return ux2Var.plus(ux2Var2);
        }
        gn2 gn2Var = new gn2((byte) 3);
        c44 c44Var = c44.a;
        ux2 ux2Var3 = (ux2) ux2Var.fold(c44Var, gn2Var);
        ux2 ux2Var4 = ux2Var2;
        if (booleanValue2) {
            ux2Var4 = ux2Var2.fold(c44Var, new gn2((byte) 4));
        }
        return ux2Var3.plus(ux2Var4);
    }

    public static final ux2 b(cy2 cy2Var, ux2 ux2Var) {
        ux2 a = a(cy2Var.c(), ux2Var, true);
        sd3 sd3Var = br3.a;
        if (a != sd3Var && a.get(bj5.b) == null) {
            return a.plus(sd3Var);
        }
        return a;
    }

    public static final wff c(hx2 hx2Var, ux2 ux2Var, Object obj) {
        wff wffVar = null;
        if ((hx2Var instanceof ey2) && ux2Var.get(xff.a) != null) {
            ey2 ey2Var = (ey2) hx2Var;
            while (true) {
                if (!(ey2Var instanceof zq3) && (ey2Var = ey2Var.getCallerFrame()) != null) {
                    if (ey2Var instanceof wff) {
                        wffVar = (wff) ey2Var;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (wffVar != null) {
                wffVar.T(ux2Var, obj);
            }
        }
        return wffVar;
    }
}
