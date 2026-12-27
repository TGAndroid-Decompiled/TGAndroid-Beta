package defpackage;
public final class ir2 implements k15 {
    public final byte a;

    public ir2(byte b) {
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        jr2 jr2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                a23 a23Var = (a23) obj2;
                str.getClass();
                a23Var.getClass();
                if (str.length() == 0) {
                    return a23Var.toString();
                }
                return str + ", " + a23Var;
            case 1:
                c23 c23Var = (c23) obj;
                a23 a23Var2 = (a23) obj2;
                c23Var.getClass();
                a23Var2.getClass();
                c23 minusKey = c23Var.minusKey(a23Var2.getKey());
                p94 p94Var = p94.a;
                if (minusKey != p94Var) {
                    sr5 sr5Var = sr5.a;
                    f23 f23Var = (f23) minusKey.get(sr5Var);
                    if (f23Var == null) {
                        jr2Var = new jr2(a23Var2, minusKey);
                    } else {
                        c23 minusKey2 = minusKey.minusKey(sr5Var);
                        if (minusKey2 == p94Var) {
                            return new jr2(f23Var, a23Var2);
                        }
                        jr2Var = new jr2(f23Var, new jr2(a23Var2, minusKey2));
                    }
                    return jr2Var;
                }
                return a23Var2;
            case 2:
                a23 a23Var3 = (a23) obj2;
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((c23) obj).plus((a23) obj2);
            case 4:
                return ((c23) obj).plus((a23) obj2);
            case 5:
                a23 a23Var4 = (a23) obj2;
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                a23 a23Var5 = (a23) obj2;
                return obj;
            case 7:
                if (obj == null) {
                    a23 a23Var6 = (a23) obj2;
                    return null;
                }
                zwd.f();
                return null;
            default:
                a23 a23Var7 = (a23) obj2;
                return (bvd) obj;
        }
    }
}
