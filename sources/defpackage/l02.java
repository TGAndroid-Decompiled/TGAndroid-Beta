package defpackage;

import java.util.HashMap;
public final class l02 extends HashMap {
    public final byte a;
    public final Object b;

    public l02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((o02) this.b).w;
                d99 d99Var = (d99) super.get(obj);
                if (d99Var == null) {
                    n02 n02Var = (n02) obj;
                    d99 d99Var2 = new d99(n02Var.c, ul.M(b), ul.M(b));
                    put(n02Var, d99Var2);
                    return d99Var2;
                }
                return d99Var;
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
                HashMap hashMap = ((fp7) this.b).f;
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
