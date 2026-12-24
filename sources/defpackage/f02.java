package defpackage;

import java.util.HashMap;
public final class f02 extends HashMap {
    public final byte a;
    public final Object b;

    public f02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((i02) this.b).w;
                cd9 cd9Var = (cd9) super.get(obj);
                if (cd9Var == null) {
                    h02 h02Var = (h02) obj;
                    cd9 cd9Var2 = new cd9(h02Var.c, bm.M(b), bm.M(b));
                    put(h02Var, cd9Var2);
                    return cd9Var2;
                }
                return cd9Var;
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
                HashMap hashMap = ((es7) this.b).f;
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
