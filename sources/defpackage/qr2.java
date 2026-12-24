package defpackage;
public final class qr2 implements q15 {
    public final byte a;

    public qr2(byte b) {
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        rr2 rr2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                i23 i23Var = (i23) obj2;
                str.getClass();
                i23Var.getClass();
                if (str.length() == 0) {
                    return i23Var.toString();
                }
                return str + ", " + i23Var;
            case 1:
                k23 k23Var = (k23) obj;
                i23 i23Var2 = (i23) obj2;
                k23Var.getClass();
                i23Var2.getClass();
                k23 minusKey = k23Var.minusKey(i23Var2.getKey());
                v94 v94Var = v94.a;
                if (minusKey != v94Var) {
                    bs5 bs5Var = bs5.a;
                    n23 n23Var = (n23) minusKey.get(bs5Var);
                    if (n23Var == null) {
                        rr2Var = new rr2(i23Var2, minusKey);
                    } else {
                        k23 minusKey2 = minusKey.minusKey(bs5Var);
                        if (minusKey2 == v94Var) {
                            return new rr2(n23Var, i23Var2);
                        }
                        rr2Var = new rr2(n23Var, new rr2(i23Var2, minusKey2));
                    }
                    return rr2Var;
                }
                return i23Var2;
            case 2:
                i23 i23Var3 = (i23) obj2;
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((k23) obj).plus((i23) obj2);
            case 4:
                return ((k23) obj).plus((i23) obj2);
            case 5:
                i23 i23Var4 = (i23) obj2;
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                i23 i23Var5 = (i23) obj2;
                return obj;
            case 7:
                if (obj == null) {
                    i23 i23Var6 = (i23) obj2;
                    return null;
                }
                w5c.o();
                return null;
            default:
                i23 i23Var7 = (i23) obj2;
                return (xbc) obj;
        }
    }
}
