package defpackage;
public abstract class mje {
    public static final qy2 a(qy2 qy2Var, qy2 qy2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) qy2Var.fold(bool, new ao2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) qy2Var2.fold(bool, new ao2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return qy2Var.plus(qy2Var2);
        }
        ao2 ao2Var = new ao2((byte) 3);
        c44 c44Var = c44.a;
        qy2 qy2Var3 = (qy2) qy2Var.fold(c44Var, ao2Var);
        qy2 qy2Var4 = qy2Var2;
        if (booleanValue2) {
            qy2Var4 = qy2Var2.fold(c44Var, new ao2((byte) 4));
        }
        return qy2Var3.plus(qy2Var4);
    }

    public static final qy2 b(yy2 yy2Var, qy2 qy2Var) {
        qy2 a = a(yy2Var.c(), qy2Var, true);
        wd3 wd3Var = hq3.a;
        if (a != wd3Var && a.get(tk2.b) == null) {
            return a.plus(wd3Var);
        }
        return a;
    }

    public static final ydc c(dy2 dy2Var, qy2 qy2Var, Object obj) {
        ydc ydcVar = null;
        if ((dy2Var instanceof az2) && qy2Var.get(zdc.a) != null) {
            az2 az2Var = (az2) dy2Var;
            while (true) {
                if (!(az2Var instanceof fq3) && (az2Var = az2Var.getCallerFrame()) != null) {
                    if (az2Var instanceof ydc) {
                        ydcVar = (ydc) az2Var;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (ydcVar != null) {
                ydcVar.T(qy2Var, obj);
            }
        }
        return ydcVar;
    }
}
