package defpackage;
public abstract class ume {
    public static final qz2 a(qz2 qz2Var, qz2 qz2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) qz2Var.fold(bool, new xo2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) qz2Var2.fold(bool, new xo2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return qz2Var.plus(qz2Var2);
        }
        xo2 xo2Var = new xo2((byte) 3);
        e54 e54Var = e54.a;
        qz2 qz2Var3 = (qz2) qz2Var.fold(e54Var, xo2Var);
        qz2 qz2Var4 = qz2Var2;
        if (booleanValue2) {
            qz2Var4 = qz2Var2.fold(e54Var, new xo2((byte) 4));
        }
        return qz2Var3.plus(qz2Var4);
    }

    public static final qz2 b(yz2 yz2Var, qz2 qz2Var) {
        qz2 a = a(yz2Var.c(), qz2Var, true);
        ye3 ye3Var = kr3.a;
        if (a != ye3Var && a.get(pl2.b) == null) {
            return a.plus(ye3Var);
        }
        return a;
    }

    public static final dhc c(dz2 dz2Var, qz2 qz2Var, Object obj) {
        dhc dhcVar = null;
        if ((dz2Var instanceof a03) && qz2Var.get(ehc.a) != null) {
            a03 a03Var = (a03) dz2Var;
            while (true) {
                if (!(a03Var instanceof ir3) && (a03Var = a03Var.getCallerFrame()) != null) {
                    if (a03Var instanceof dhc) {
                        dhcVar = (dhc) a03Var;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (dhcVar != null) {
                dhcVar.T(qz2Var, obj);
            }
        }
        return dhcVar;
    }
}
