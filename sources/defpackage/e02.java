package defpackage;

import java.util.HashMap;
public final class e02 extends HashMap {
    public final byte a;
    public final Object b;

    public e02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((h02) this.b).w;
                q49 q49Var = (q49) super.get(obj);
                if (q49Var == null) {
                    g02 g02Var = (g02) obj;
                    q49 q49Var2 = new q49(g02Var.c, hm.L(b), hm.L(b));
                    put(g02Var, q49Var2);
                    return q49Var2;
                }
                return q49Var;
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
                HashMap hashMap = ((rm7) this.b).f;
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
