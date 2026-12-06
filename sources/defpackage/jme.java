package defpackage;
public abstract class jme {
    public static final oz2 a(oz2 oz2Var, oz2 oz2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) oz2Var.fold(bool, new so2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) oz2Var2.fold(bool, new so2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return oz2Var.plus(oz2Var2);
        }
        so2 so2Var = new so2((byte) 3);
        c54 c54Var = c54.a;
        oz2 oz2Var3 = (oz2) oz2Var.fold(c54Var, so2Var);
        oz2 oz2Var4 = oz2Var2;
        if (booleanValue2) {
            oz2Var4 = oz2Var2.fold(c54Var, new so2((byte) 4));
        }
        return oz2Var3.plus(oz2Var4);
    }

    public static final oz2 b(wz2 wz2Var, oz2 oz2Var) {
        oz2 a = a(wz2Var.c(), oz2Var, true);
        ve3 ve3Var = ir3.a;
        if (a != ve3Var && a.get(ll2.b) == null) {
            return a.plus(ve3Var);
        }
        return a;
    }

    public static final ugc c(bz2 bz2Var, oz2 oz2Var, Object obj) {
        ugc ugcVar = null;
        if ((bz2Var instanceof yz2) && oz2Var.get(vgc.a) != null) {
            yz2 yz2Var = (yz2) bz2Var;
            while (true) {
                if (!(yz2Var instanceof gr3) && (yz2Var = yz2Var.getCallerFrame()) != null) {
                    if (yz2Var instanceof ugc) {
                        ugcVar = (ugc) yz2Var;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (ugcVar != null) {
                ugcVar.T(oz2Var, obj);
            }
        }
        return ugcVar;
    }
}
