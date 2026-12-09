package defpackage;
public abstract class cne {
    public static final tz2 a(tz2 tz2Var, tz2 tz2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) tz2Var.fold(bool, new xo2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) tz2Var2.fold(bool, new xo2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return tz2Var.plus(tz2Var2);
        }
        xo2 xo2Var = new xo2((byte) 3);
        g54 g54Var = g54.a;
        tz2 tz2Var3 = (tz2) tz2Var.fold(g54Var, xo2Var);
        tz2 tz2Var4 = tz2Var2;
        if (booleanValue2) {
            tz2Var4 = tz2Var2.fold(g54Var, new xo2((byte) 4));
        }
        return tz2Var3.plus(tz2Var4);
    }

    public static final tz2 b(b03 b03Var, tz2 tz2Var) {
        tz2 a = a(b03Var.c(), tz2Var, true);
        af3 af3Var = lr3.a;
        if (a != af3Var && a.get(pl2.b) == null) {
            return a.plus(af3Var);
        }
        return a;
    }

    public static final ohc c(gz2 gz2Var, tz2 tz2Var, Object obj) {
        ohc ohcVar = null;
        if ((gz2Var instanceof d03) && tz2Var.get(phc.a) != null) {
            d03 d03Var = (d03) gz2Var;
            while (true) {
                if (!(d03Var instanceof jr3) && (d03Var = d03Var.getCallerFrame()) != null) {
                    if (d03Var instanceof ohc) {
                        ohcVar = (ohc) d03Var;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (ohcVar != null) {
                ohcVar.T(tz2Var, obj);
            }
        }
        return ohcVar;
    }
}
