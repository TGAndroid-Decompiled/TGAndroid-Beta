package defpackage;

import java.util.HashMap;
public final class p02 extends HashMap {
    public final byte a;
    public final Object b;

    public p02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((s02) this.b).w;
                ia9 ia9Var = (ia9) super.get(obj);
                if (ia9Var == null) {
                    r02 r02Var = (r02) obj;
                    ia9 ia9Var2 = new ia9(r02Var.c, bm.M(b), bm.M(b));
                    put(r02Var, ia9Var2);
                    return ia9Var2;
                }
                return ia9Var;
            default:
                return super.get(obj);
        }
    }

    @Override
    public final Object put(Object obj, Object obj2) {
        String lowerCase;
        switch (this.a) {
            case 1:
                String str = (String) obj;
                String str2 = (String) obj2;
                HashMap hashMap = ((nq7) this.b).f;
                if (str == null) {
                    lowerCase = str;
                } else {
                    lowerCase = str.toLowerCase();
                }
                hashMap.put(lowerCase, str2);
                return (String) super.put(str, str2);
            default:
                return super.put(obj, obj2);
        }
    }
}
