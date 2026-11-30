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
                p59 p59Var = (p59) super.get(obj);
                if (p59Var == null) {
                    kz1 kz1Var = (kz1) obj;
                    p59 p59Var2 = new p59(kz1Var.c, hl.M(b), hl.M(b));
                    put(kz1Var, p59Var2);
                    return p59Var2;
                }
                return p59Var;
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
                HashMap hashMap = ((ym7) this.b).f;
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
