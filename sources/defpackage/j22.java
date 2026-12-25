package defpackage;

import java.util.HashMap;
public final class j22 extends HashMap {
    public final byte a;
    public final Object b;

    public j22(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((m22) this.b).w;
                vi9 vi9Var = (vi9) super.get(obj);
                if (vi9Var == null) {
                    l22 l22Var = (l22) obj;
                    vi9 vi9Var2 = new vi9(l22Var.c, cn.M(b), cn.M(b));
                    put(l22Var, vi9Var2);
                    return vi9Var2;
                }
                return vi9Var;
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
                HashMap hashMap = ((cy7) this.b).f;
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
