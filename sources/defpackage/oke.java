package defpackage;
public abstract class oke {
    public static final jz2 a(jz2 jz2Var, jz2 jz2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) jz2Var.fold(bool, new no2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) jz2Var2.fold(bool, new no2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return jz2Var.plus(jz2Var2);
        }
        no2 no2Var = new no2((byte) 3);
        x44 x44Var = x44.a;
        jz2 jz2Var3 = (jz2) jz2Var.fold(x44Var, no2Var);
        jz2 jz2Var4 = jz2Var2;
        if (booleanValue2) {
            jz2Var4 = jz2Var2.fold(x44Var, new no2((byte) 4));
        }
        return jz2Var3.plus(jz2Var4);
    }

    public static final jz2 b(rz2 rz2Var, jz2 jz2Var) {
        jz2 a = a(rz2Var.c(), jz2Var, true);
        pe3 pe3Var = cr3.a;
        if (a != pe3Var && a.get(gl2.b) == null) {
            return a.plus(pe3Var);
        }
        return a;
    }

    public static final xec c(wy2 wy2Var, jz2 jz2Var, Object obj) {
        xec xecVar = null;
        if ((wy2Var instanceof tz2) && jz2Var.get(yec.a) != null) {
            tz2 tz2Var = (tz2) wy2Var;
            while (true) {
                if (!(tz2Var instanceof ar3) && (tz2Var = tz2Var.getCallerFrame()) != null) {
                    if (tz2Var instanceof xec) {
                        xecVar = (xec) tz2Var;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (xecVar != null) {
                xecVar.T(jz2Var, obj);
            }
        }
        return xecVar;
    }
}
