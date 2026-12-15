package defpackage;
public final class jp2 implements jw4 {
    public final byte a;

    public jp2(byte b) {
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        kp2 kp2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                b03 b03Var = (b03) obj2;
                str.getClass();
                b03Var.getClass();
                if (str.length() == 0) {
                    return b03Var.toString();
                }
                return str + ", " + b03Var;
            case 1:
                d03 d03Var = (d03) obj;
                b03 b03Var2 = (b03) obj2;
                d03Var.getClass();
                b03Var2.getClass();
                d03 minusKey = d03Var.minusKey(b03Var2.getKey());
                v54 v54Var = v54.a;
                if (minusKey != v54Var) {
                    bm2 bm2Var = bm2.b;
                    g03 g03Var = (g03) minusKey.get(bm2Var);
                    if (g03Var == null) {
                        kp2Var = new kp2(b03Var2, minusKey);
                    } else {
                        d03 minusKey2 = minusKey.minusKey(bm2Var);
                        if (minusKey2 == v54Var) {
                            return new kp2(g03Var, b03Var2);
                        }
                        kp2Var = new kp2(g03Var, new kp2(b03Var2, minusKey2));
                    }
                    return kp2Var;
                }
                return b03Var2;
            case 2:
                b03 b03Var3 = (b03) obj2;
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((d03) obj).plus((b03) obj2);
            case 4:
                return ((d03) obj).plus((b03) obj2);
            case 5:
                b03 b03Var4 = (b03) obj2;
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                b03 b03Var5 = (b03) obj2;
                return obj;
            case 7:
                if (obj == null) {
                    b03 b03Var6 = (b03) obj2;
                    return null;
                }
                rfc.e();
                return null;
            default:
                b03 b03Var7 = (b03) obj2;
                return (q1c) obj;
        }
    }
}
