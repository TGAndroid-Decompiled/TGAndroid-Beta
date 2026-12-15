package defpackage;

import java.util.HashMap;
public final class m02 extends HashMap {
    public final byte a;
    public final Object b;

    public m02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((p02) this.b).w;
                ab9 ab9Var = (ab9) super.get(obj);
                if (ab9Var == null) {
                    o02 o02Var = (o02) obj;
                    ab9 ab9Var2 = new ab9(o02Var.c, bm.M(b), bm.M(b));
                    put(o02Var, ab9Var2);
                    return ab9Var2;
                }
                return ab9Var;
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
                HashMap hashMap = ((wq7) this.b).f;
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
