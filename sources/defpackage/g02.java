package defpackage;

import java.util.HashMap;
public final class g02 extends HashMap {
    public final byte a;
    public final Object b;

    public g02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((j02) this.b).w;
                k79 k79Var = (k79) super.get(obj);
                if (k79Var == null) {
                    i02 i02Var = (i02) obj;
                    k79 k79Var2 = new k79(i02Var.c, ol.M(b), ol.M(b));
                    put(i02Var, k79Var2);
                    return k79Var2;
                }
                return k79Var;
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
                HashMap hashMap = ((no7) this.b).f;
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
