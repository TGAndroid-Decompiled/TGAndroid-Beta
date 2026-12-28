package defpackage;

import java.util.HashMap;
public final class j02 extends HashMap {
    public final byte a;
    public final Object b;

    public j02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((m02) this.b).w;
                pa9 pa9Var = (pa9) super.get(obj);
                if (pa9Var == null) {
                    l02 l02Var = (l02) obj;
                    pa9 pa9Var2 = new pa9(l02Var.c, nm.M(b), nm.M(b));
                    put(l02Var, pa9Var2);
                    return pa9Var2;
                }
                return pa9Var;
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
                HashMap hashMap = ((hr7) this.b).f;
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
