package defpackage;
public final class no2 implements av4 {
    public final byte a;

    public no2(byte b) {
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        oo2 oo2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                hz2 hz2Var = (hz2) obj2;
                str.getClass();
                hz2Var.getClass();
                if (str.length() == 0) {
                    return hz2Var.toString();
                }
                return str + ", " + hz2Var;
            case 1:
                jz2 jz2Var = (jz2) obj;
                hz2 hz2Var2 = (hz2) obj2;
                jz2Var.getClass();
                hz2Var2.getClass();
                jz2 minusKey = jz2Var.minusKey(hz2Var2.getKey());
                x44 x44Var = x44.a;
                if (minusKey != x44Var) {
                    gl2 gl2Var = gl2.b;
                    mz2 mz2Var = (mz2) minusKey.get(gl2Var);
                    if (mz2Var == null) {
                        oo2Var = new oo2(hz2Var2, minusKey);
                    } else {
                        jz2 minusKey2 = minusKey.minusKey(gl2Var);
                        if (minusKey2 == x44Var) {
                            return new oo2(mz2Var, hz2Var2);
                        }
                        oo2Var = new oo2(mz2Var, new oo2(hz2Var2, minusKey2));
                    }
                    return oo2Var;
                }
                return hz2Var2;
            case 2:
                hz2 hz2Var3 = (hz2) obj2;
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((jz2) obj).plus((hz2) obj2);
            case 4:
                return ((jz2) obj).plus((hz2) obj2);
            case 5:
                hz2 hz2Var4 = (hz2) obj2;
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                hz2 hz2Var5 = (hz2) obj2;
                return obj;
            case 7:
                if (obj == null) {
                    hz2 hz2Var6 = (hz2) obj2;
                    return null;
                }
                rkc.c();
                return null;
            default:
                hz2 hz2Var7 = (hz2) obj2;
                return (cxb) obj;
        }
    }
}
