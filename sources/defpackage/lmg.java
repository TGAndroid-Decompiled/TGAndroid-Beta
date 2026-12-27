package defpackage;
public abstract class lmg {
    public static final c23 a(c23 c23Var, c23 c23Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) c23Var.fold(bool, new ir2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) c23Var2.fold(bool, new ir2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return c23Var.plus(c23Var2);
        }
        ir2 ir2Var = new ir2((byte) 3);
        p94 p94Var = p94.a;
        c23 c23Var3 = (c23) c23Var.fold(p94Var, ir2Var);
        c23 c23Var4 = c23Var2;
        if (booleanValue2) {
            c23Var4 = c23Var2.fold(p94Var, new ir2((byte) 4));
        }
        return c23Var3.plus(c23Var4);
    }

    public static final c23 b(k23 k23Var, c23 c23Var) {
        c23 a = a(k23Var.c(), c23Var, true);
        di3 di3Var = rv3.a;
        if (a != di3Var && a.get(sr5.a) == null) {
            return a.plus(di3Var);
        }
        return a;
    }

    public static final ide c(p13 p13Var, c23 c23Var, Object obj) {
        ide ideVar = null;
        if ((p13Var instanceof m23) && c23Var.get(jde.a) != null) {
            m23 m23Var = (m23) p13Var;
            while (true) {
                if (!(m23Var instanceof pv3) && (m23Var = m23Var.getCallerFrame()) != null) {
                    if (m23Var instanceof ide) {
                        ideVar = (ide) m23Var;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (ideVar != null) {
                ideVar.T(c23Var, obj);
            }
        }
        return ideVar;
    }
}
