package defpackage;
public abstract class dpe {
    public static final d03 a(d03 d03Var, d03 d03Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) d03Var.fold(bool, new jp2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) d03Var2.fold(bool, new jp2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return d03Var.plus(d03Var2);
        }
        jp2 jp2Var = new jp2((byte) 3);
        u54 u54Var = u54.a;
        d03 d03Var3 = (d03) d03Var.fold(u54Var, jp2Var);
        d03 d03Var4 = d03Var2;
        if (booleanValue2) {
            d03Var4 = d03Var2.fold(u54Var, new jp2((byte) 4));
        }
        return d03Var3.plus(d03Var4);
    }

    public static final d03 b(l03 l03Var, d03 d03Var) {
        d03 a = a(l03Var.c(), d03Var, true);
        mf3 mf3Var = as3.a;
        if (a != mf3Var && a.get(bm2.b) == null) {
            return a.plus(mf3Var);
        }
        return a;
    }

    public static final djc c(qz2 qz2Var, d03 d03Var, Object obj) {
        djc djcVar = null;
        if ((qz2Var instanceof n03) && d03Var.get(ejc.a) != null) {
            n03 n03Var = (n03) qz2Var;
            while (true) {
                if (!(n03Var instanceof yr3) && (n03Var = n03Var.getCallerFrame()) != null) {
                    if (n03Var instanceof djc) {
                        djcVar = (djc) n03Var;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (djcVar != null) {
                djcVar.T(d03Var, obj);
            }
        }
        return djcVar;
    }
}
