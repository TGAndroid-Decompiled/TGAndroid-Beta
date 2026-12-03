package defpackage;
public final class oo2 implements bv4 {
    public final byte a;

    public oo2(byte b) {
        this.a = b;
    }

    @Override
    public final Object invoke(Object obj, Object obj2) {
        po2 po2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                iz2 iz2Var = (iz2) obj2;
                str.getClass();
                iz2Var.getClass();
                if (str.length() == 0) {
                    return iz2Var.toString();
                }
                return str + ", " + iz2Var;
            case 1:
                kz2 kz2Var = (kz2) obj;
                iz2 iz2Var2 = (iz2) obj2;
                kz2Var.getClass();
                iz2Var2.getClass();
                kz2 minusKey = kz2Var.minusKey(iz2Var2.getKey());
                y44 y44Var = y44.a;
                if (minusKey != y44Var) {
                    hl2 hl2Var = hl2.b;
                    nz2 nz2Var = (nz2) minusKey.get(hl2Var);
                    if (nz2Var == null) {
                        po2Var = new po2(iz2Var2, minusKey);
                    } else {
                        kz2 minusKey2 = minusKey.minusKey(hl2Var);
                        if (minusKey2 == y44Var) {
                            return new po2(nz2Var, iz2Var2);
                        }
                        po2Var = new po2(nz2Var, new po2(iz2Var2, minusKey2));
                    }
                    return po2Var;
                }
                return iz2Var2;
            case 2:
                iz2 iz2Var3 = (iz2) obj2;
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((kz2) obj).plus((iz2) obj2);
            case 4:
                return ((kz2) obj).plus((iz2) obj2);
            case 5:
                iz2 iz2Var4 = (iz2) obj2;
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                iz2 iz2Var5 = (iz2) obj2;
                return obj;
            case 7:
                if (obj == null) {
                    iz2 iz2Var6 = (iz2) obj2;
                    return null;
                }
                rkc.c();
                return null;
            default:
                iz2 iz2Var7 = (iz2) obj2;
                return (bxb) obj;
        }
    }
}
