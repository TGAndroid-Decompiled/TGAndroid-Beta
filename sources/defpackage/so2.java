package defpackage;
public final class so2 implements ov4 {
    public final byte a;

    public so2(byte b) {
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        to2 to2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                mz2 mz2Var = (mz2) obj2;
                str.getClass();
                mz2Var.getClass();
                if (str.length() == 0) {
                    return mz2Var.toString();
                }
                return str + ", " + mz2Var;
            case 1:
                oz2 oz2Var = (oz2) obj;
                mz2 mz2Var2 = (mz2) obj2;
                oz2Var.getClass();
                mz2Var2.getClass();
                oz2 minusKey = oz2Var.minusKey(mz2Var2.getKey());
                c54 c54Var = c54.a;
                if (minusKey != c54Var) {
                    ll2 ll2Var = ll2.b;
                    rz2 rz2Var = (rz2) minusKey.get(ll2Var);
                    if (rz2Var == null) {
                        to2Var = new to2(mz2Var2, minusKey);
                    } else {
                        oz2 minusKey2 = minusKey.minusKey(ll2Var);
                        if (minusKey2 == c54Var) {
                            return new to2(rz2Var, mz2Var2);
                        }
                        to2Var = new to2(rz2Var, new to2(mz2Var2, minusKey2));
                    }
                    return to2Var;
                }
                return mz2Var2;
            case 2:
                mz2 mz2Var3 = (mz2) obj2;
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((oz2) obj).plus((mz2) obj2);
            case 4:
                return ((oz2) obj).plus((mz2) obj2);
            case 5:
                mz2 mz2Var4 = (mz2) obj2;
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                mz2 mz2Var5 = (mz2) obj2;
                return obj;
            case 7:
                if (obj == null) {
                    mz2 mz2Var6 = (mz2) obj2;
                    return null;
                }
                lec.d();
                return null;
            default:
                mz2 mz2Var7 = (mz2) obj2;
                return (zyb) obj;
        }
    }
}
