package defpackage;

import java.util.HashMap;
public final class e22 extends HashMap {
    public final byte a;
    public final Object b;

    public e22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((h22) this.b).w;
                qj9 qj9Var = (qj9) super.get(obj);
                if (qj9Var == null) {
                    g22 g22Var = (g22) obj;
                    qj9 qj9Var2 = new qj9(g22Var.c, an.M(b), an.M(b));
                    put(g22Var, qj9Var2);
                    return qj9Var2;
                }
                return qj9Var;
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
                HashMap hashMap = ((ny7) this.b).f;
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
