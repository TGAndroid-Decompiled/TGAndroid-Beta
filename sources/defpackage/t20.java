package defpackage;

import java.util.Map;
public final class t20 implements rz8 {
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
                if (((xe4) obj).b == null) {
                    return false;
                }
                return true;
            case 4:
                if (((xe4) obj).c == null) {
                    return false;
                }
                return true;
            case 5:
                j46 j46Var = (j46) obj;
                if (!j46Var.b.equals("com.apple.iTunes") || !j46Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
            case 6:
                return sdf.a(((p14) obj).a, new t20((byte) 9));
            case 7:
                return sdf.a(((p14) obj).a, new t20((byte) 8));
            case 8:
                return !((o14) obj).f.b.isEmpty();
            default:
                return !((o14) obj).f.a.isEmpty();
        }
    }
}
