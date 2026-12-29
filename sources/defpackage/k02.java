package defpackage;

import java.util.HashMap;
public final class k02 extends HashMap {
    public final byte a;
    public final Object b;

    public k02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((n02) this.b).w;
                ic9 ic9Var = (ic9) super.get(obj);
                if (ic9Var == null) {
                    m02 m02Var = (m02) obj;
                    ic9 ic9Var2 = new ic9(m02Var.c, nm.M(b), nm.M(b));
                    put(m02Var, ic9Var2);
                    return ic9Var2;
                }
                return ic9Var;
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
                HashMap hashMap = ((ms7) this.b).f;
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
