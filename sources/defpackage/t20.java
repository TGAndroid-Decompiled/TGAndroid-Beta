package defpackage;

import java.util.Map;
public final class t20 implements q09 {
    public final byte a;

    public t20(byte b) {
        this.a = b;
    }

    @Override
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                return !((u20) obj).a.m;
            case 1:
                if (((Map.Entry) obj).getKey() == null) {
                    return false;
                }
                return true;
            case 2:
                if (((String) obj) == null) {
                    return false;
                }
                return true;
            case 3:
                if (((ze4) obj).b == null) {
                    return false;
                }
                return true;
            case 4:
                if (((ze4) obj).c == null) {
                    return false;
                }
                return true;
            case 5:
                m46 m46Var = (m46) obj;
                if (!m46Var.b.equals("com.apple.iTunes") || !m46Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
            case 6:
                return xef.a(((r14) obj).a, new t20((byte) 9));
            case 7:
                return xef.a(((r14) obj).a, new t20((byte) 8));
            case 8:
                return !((q14) obj).f.b.isEmpty();
            default:
                return !((q14) obj).f.a.isEmpty();
        }
    }
}
