package defpackage;
public final class hp2 implements ow4 {
    public final byte a;

    public hp2(byte b) {
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        ip2 ip2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                yz2 yz2Var = (yz2) obj2;
                str.getClass();
                yz2Var.getClass();
                if (str.length() == 0) {
                    return yz2Var.toString();
                }
                return str + ", " + yz2Var;
            case 1:
                a03 a03Var = (a03) obj;
                yz2 yz2Var2 = (yz2) obj2;
                a03Var.getClass();
                yz2Var2.getClass();
                a03 minusKey = a03Var.minusKey(yz2Var2.getKey());
                t54 t54Var = t54.a;
                if (minusKey != t54Var) {
                    bm2 bm2Var = bm2.b;
                    d03 d03Var = (d03) minusKey.get(bm2Var);
                    if (d03Var == null) {
                        ip2Var = new ip2(yz2Var2, minusKey);
                    } else {
                        a03 minusKey2 = minusKey.minusKey(bm2Var);
                        if (minusKey2 == t54Var) {
                            return new ip2(d03Var, yz2Var2);
                        }
                        ip2Var = new ip2(d03Var, new ip2(yz2Var2, minusKey2));
                    }
                    return ip2Var;
                }
                return yz2Var2;
            case 2:
                yz2 yz2Var3 = (yz2) obj2;
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((a03) obj).plus((yz2) obj2);
            case 4:
                return ((a03) obj).plus((yz2) obj2);
            case 5:
                yz2 yz2Var4 = (yz2) obj2;
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                yz2 yz2Var5 = (yz2) obj2;
                return obj;
            case 7:
                if (obj == null) {
                    yz2 yz2Var6 = (yz2) obj2;
                    return null;
                }
                xhc.e();
                return null;
            default:
                yz2 yz2Var7 = (yz2) obj2;
                return (a4c) obj;
        }
    }
}
