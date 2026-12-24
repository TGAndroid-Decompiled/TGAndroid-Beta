package defpackage;

import java.util.HashMap;
public final class l22 extends HashMap {
    public final byte a;
    public final Object b;

    public l22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((o22) this.b).w;
                vj9 vj9Var = (vj9) super.get(obj);
                if (vj9Var == null) {
                    n22 n22Var = (n22) obj;
                    vj9 vj9Var2 = new vj9(n22Var.c, cn.M(b), cn.M(b));
                    put(n22Var, vj9Var2);
                    return vj9Var2;
                }
                return vj9Var;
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
                HashMap hashMap = ((qy7) this.b).f;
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
