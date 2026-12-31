package defpackage;

import java.util.HashMap;
public final class gz1 extends HashMap {
    public final byte a;
    public final Object b;

    public gz1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((jz1) this.b).w;
                a79 a79Var = (a79) super.get(obj);
                if (a79Var == null) {
                    iz1 iz1Var = (iz1) obj;
                    a79 a79Var2 = new a79(iz1Var.c, pm.M(b), pm.M(b));
                    put(iz1Var, a79Var2);
                    return a79Var2;
                }
                return a79Var;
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
                HashMap hashMap = ((go7) this.b).f;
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
