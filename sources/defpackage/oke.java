package defpackage;
public abstract class oke {
    public static final kz2 a(kz2 kz2Var, kz2 kz2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) kz2Var.fold(bool, new oo2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) kz2Var2.fold(bool, new oo2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return kz2Var.plus(kz2Var2);
        }
        oo2 oo2Var = new oo2((byte) 3);
        y44 y44Var = y44.a;
        kz2 kz2Var3 = (kz2) kz2Var.fold(y44Var, oo2Var);
        kz2 kz2Var4 = kz2Var2;
        if (booleanValue2) {
            kz2Var4 = kz2Var2.fold(y44Var, new oo2((byte) 4));
        }
        return kz2Var3.plus(kz2Var4);
    }

    public static final kz2 b(sz2 sz2Var, kz2 kz2Var) {
        kz2 a = a(sz2Var.c(), kz2Var, true);
        qe3 qe3Var = dr3.a;
        if (a != qe3Var && a.get(hl2.b) == null) {
            return a.plus(qe3Var);
        }
        return a;
    }

    public static final yec c(xy2 xy2Var, kz2 kz2Var, Object obj) {
        yec yecVar = null;
        if ((xy2Var instanceof uz2) && kz2Var.get(zec.a) != null) {
            uz2 uz2Var = (uz2) xy2Var;
            while (true) {
                if (!(uz2Var instanceof br3) && (uz2Var = uz2Var.getCallerFrame()) != null) {
                    if (uz2Var instanceof yec) {
                        yecVar = (yec) uz2Var;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (yecVar != null) {
                yecVar.T(kz2Var, obj);
            }
        }
        return yecVar;
    }
}
