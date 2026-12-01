package defpackage;

import java.util.HashMap;
public final class tz1 extends HashMap {
    public final byte a;
    public final Object b;

    public tz1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final Object get(Object obj) {
        switch (this.a) {
            case 0:
                byte b = ((wz1) this.b).w;
                o69 o69Var = (o69) super.get(obj);
                if (o69Var == null) {
                    vz1 vz1Var = (vz1) obj;
                    o69 o69Var2 = new o69(vz1Var.c, gl.M(b), gl.M(b));
                    put(vz1Var, o69Var2);
                    return o69Var2;
                }
                return o69Var;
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
                HashMap hashMap = ((xn7) this.b).f;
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
