package defpackage;
public final class gn2 implements vu4 {
    public final byte a;

    public gn2(byte b) {
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        hn2 hn2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                sx2 sx2Var = (sx2) obj2;
                str.getClass();
                sx2Var.getClass();
                if (str.length() == 0) {
                    return sx2Var.toString();
                }
                return str + ", " + sx2Var;
            case 1:
                ux2 ux2Var = (ux2) obj;
                sx2 sx2Var2 = (sx2) obj2;
                ux2Var.getClass();
                sx2Var2.getClass();
                ux2 minusKey = ux2Var.minusKey(sx2Var2.getKey());
                c44 c44Var = c44.a;
                if (minusKey != c44Var) {
                    bj5 bj5Var = bj5.b;
                    xx2 xx2Var = (xx2) minusKey.get(bj5Var);
                    if (xx2Var == null) {
                        hn2Var = new hn2(sx2Var2, minusKey);
                    } else {
                        ux2 minusKey2 = minusKey.minusKey(bj5Var);
                        if (minusKey2 == c44Var) {
                            return new hn2(xx2Var, sx2Var2);
                        }
                        hn2Var = new hn2(xx2Var, new hn2(sx2Var2, minusKey2));
                    }
                    return hn2Var;
                }
                return sx2Var2;
            case 2:
                sx2 sx2Var3 = (sx2) obj2;
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((ux2) obj).plus((sx2) obj2);
            case 4:
                return ((ux2) obj).plus((sx2) obj2);
            case 5:
                sx2 sx2Var4 = (sx2) obj2;
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                sx2 sx2Var5 = (sx2) obj2;
                return obj;
            case 7:
                if (obj == null) {
                    sx2 sx2Var6 = (sx2) obj2;
                    return null;
                }
                v8f.e();
                return null;
            default:
                sx2 sx2Var7 = (sx2) obj2;
                return (aye) obj;
        }
    }
}
