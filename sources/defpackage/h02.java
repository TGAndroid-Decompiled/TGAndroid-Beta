package defpackage;

import java.util.HashMap;
public final class h02 extends HashMap {
    public final byte a;
    public final Object b;

    public h02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((k02) this.b).w;
                l79 l79Var = (l79) super.get(obj);
                if (l79Var == null) {
                    j02 j02Var = (j02) obj;
                    l79 l79Var2 = new l79(j02Var.c, pl.M(b), pl.M(b));
                    put(j02Var, l79Var2);
                    return l79Var2;
                }
                return l79Var;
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
                HashMap hashMap = ((oo7) this.b).f;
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
