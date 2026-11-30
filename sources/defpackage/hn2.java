package defpackage;
public final class hn2 implements kt4 {
    public final byte a;

    public hn2(byte b) {
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        in2 in2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                vx2 vx2Var = (vx2) obj2;
                str.getClass();
                vx2Var.getClass();
                if (str.length() == 0) {
                    return vx2Var.toString();
                }
                return str + ", " + vx2Var;
            case 1:
                xx2 xx2Var = (xx2) obj;
                vx2 vx2Var2 = (vx2) obj2;
                xx2Var.getClass();
                vx2Var2.getClass();
                xx2 minusKey = xx2Var.minusKey(vx2Var2.getKey());
                g34 g34Var = g34.a;
                if (minusKey != g34Var) {
                    ak2 ak2Var = ak2.b;
                    ay2 ay2Var = (ay2) minusKey.get(ak2Var);
                    if (ay2Var == null) {
                        in2Var = new in2(vx2Var2, minusKey);
                    } else {
                        xx2 minusKey2 = minusKey.minusKey(ak2Var);
                        if (minusKey2 == g34Var) {
                            return new in2(ay2Var, vx2Var2);
                        }
                        in2Var = new in2(ay2Var, new in2(vx2Var2, minusKey2));
                    }
                    return in2Var;
                }
                return vx2Var2;
            case 2:
                vx2 vx2Var3 = (vx2) obj2;
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((xx2) obj).plus((vx2) obj2);
            case 4:
                return ((xx2) obj).plus((vx2) obj2);
            case 5:
                vx2 vx2Var4 = (vx2) obj2;
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                vx2 vx2Var5 = (vx2) obj2;
                return obj;
            case 7:
                if (obj == null) {
                    vx2 vx2Var6 = (vx2) obj2;
                    return null;
                }
                fhc.d();
                return null;
            default:
                vx2 vx2Var7 = (vx2) obj2;
                return (cvb) obj;
        }
    }
}
