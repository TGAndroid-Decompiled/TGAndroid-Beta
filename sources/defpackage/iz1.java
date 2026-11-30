package defpackage;

import java.util.HashMap;
public final class iz1 extends HashMap {
    public final byte a;
    public final Object b;

    public iz1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((lz1) this.b).w;
                j49 j49Var = (j49) super.get(obj);
                if (j49Var == null) {
                    kz1 kz1Var = (kz1) obj;
                    j49 j49Var2 = new j49(kz1Var.c, gl.M(b), gl.M(b));
                    put(kz1Var, j49Var2);
                    return j49Var2;
                }
                return j49Var;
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
                HashMap hashMap = ((wl7) this.b).f;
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
