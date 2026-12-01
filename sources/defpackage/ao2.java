package defpackage;
public final class ao2 implements hu4 {
    public final byte a;

    public ao2(byte b) {
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        bo2 bo2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                oy2 oy2Var = (oy2) obj2;
                str.getClass();
                oy2Var.getClass();
                if (str.length() == 0) {
                    return oy2Var.toString();
                }
                return str + ", " + oy2Var;
            case 1:
                qy2 qy2Var = (qy2) obj;
                oy2 oy2Var2 = (oy2) obj2;
                qy2Var.getClass();
                oy2Var2.getClass();
                qy2 minusKey = qy2Var.minusKey(oy2Var2.getKey());
                d44 d44Var = d44.a;
                if (minusKey != d44Var) {
                    tk2 tk2Var = tk2.b;
                    ty2 ty2Var = (ty2) minusKey.get(tk2Var);
                    if (ty2Var == null) {
                        bo2Var = new bo2(oy2Var2, minusKey);
                    } else {
                        qy2 minusKey2 = minusKey.minusKey(tk2Var);
                        if (minusKey2 == d44Var) {
                            return new bo2(ty2Var, oy2Var2);
                        }
                        bo2Var = new bo2(ty2Var, new bo2(oy2Var2, minusKey2));
                    }
                    return bo2Var;
                }
                return oy2Var2;
            case 2:
                oy2 oy2Var3 = (oy2) obj2;
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((qy2) obj).plus((oy2) obj2);
            case 4:
                return ((qy2) obj).plus((oy2) obj2);
            case 5:
                oy2 oy2Var4 = (oy2) obj2;
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                oy2 oy2Var5 = (oy2) obj2;
                return obj;
            case 7:
                if (obj == null) {
                    oy2 oy2Var6 = (oy2) obj2;
                    return null;
                }
                kic.d();
                return null;
            default:
                oy2 oy2Var7 = (oy2) obj2;
                return (hwb) obj;
        }
    }
}
