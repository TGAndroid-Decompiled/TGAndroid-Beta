package defpackage;
public final class eo2 implements kt4 {
    public final byte a;

    public eo2(byte b) {
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        fo2 fo2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                qy2 qy2Var = (qy2) obj2;
                str.getClass();
                qy2Var.getClass();
                if (str.length() == 0) {
                    return qy2Var.toString();
                }
                return str + ", " + qy2Var;
            case 1:
                sy2 sy2Var = (sy2) obj;
                qy2 qy2Var2 = (qy2) obj2;
                sy2Var.getClass();
                qy2Var2.getClass();
                sy2 minusKey = sy2Var.minusKey(qy2Var2.getKey());
                z34 z34Var = z34.a;
                if (minusKey != z34Var) {
                    yk2 yk2Var = yk2.b;
                    vy2 vy2Var = (vy2) minusKey.get(yk2Var);
                    if (vy2Var == null) {
                        fo2Var = new fo2(qy2Var2, minusKey);
                    } else {
                        sy2 minusKey2 = minusKey.minusKey(yk2Var);
                        if (minusKey2 == z34Var) {
                            return new fo2(vy2Var, qy2Var2);
                        }
                        fo2Var = new fo2(vy2Var, new fo2(qy2Var2, minusKey2));
                    }
                    return fo2Var;
                }
                return qy2Var2;
            case 2:
                qy2 qy2Var3 = (qy2) obj2;
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((sy2) obj).plus((qy2) obj2);
            case 4:
                return ((sy2) obj).plus((qy2) obj2);
            case 5:
                qy2 qy2Var4 = (qy2) obj2;
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                qy2 qy2Var5 = (qy2) obj2;
                return obj;
            case 7:
                if (obj == null) {
                    qy2 qy2Var6 = (qy2) obj2;
                    return null;
                }
                xjc.d();
                return null;
            default:
                qy2 qy2Var7 = (qy2) obj2;
                return (hub) obj;
        }
    }
}
