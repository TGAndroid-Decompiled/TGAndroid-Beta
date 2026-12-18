package defpackage;

import java.util.HashMap;
public final class o12 extends HashMap {
    public final byte a;
    public final Object b;

    public o12(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((r12) this.b).w;
                bi9 bi9Var = (bi9) super.get(obj);
                if (bi9Var == null) {
                    q12 q12Var = (q12) obj;
                    bi9 bi9Var2 = new bi9(q12Var.c, cm.M(b), cm.M(b));
                    put(q12Var, bi9Var2);
                    return bi9Var2;
                }
                return bi9Var;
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
                HashMap hashMap = ((fx7) this.b).f;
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
