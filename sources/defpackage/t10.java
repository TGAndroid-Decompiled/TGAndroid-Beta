package defpackage;

import java.util.Map;
public final class t10 implements dz8 {
    public final byte a;

    public t10(byte b) {
        this.a = b;
    }

    @Override
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                return !((u10) obj).a.m;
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
                if (((vd4) obj).b == null) {
                    return false;
                }
                return true;
            case 4:
                if (((vd4) obj).c == null) {
                    return false;
                }
                return true;
            case 5:
                f36 f36Var = (f36) obj;
                if (!f36Var.b.equals("com.apple.iTunes") || !f36Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
            case 6:
                return kcf.a(((k04) obj).a, new t10((byte) 9));
            case 7:
                return kcf.a(((k04) obj).a, new t10((byte) 8));
            case 8:
                return !((j04) obj).f.b.isEmpty();
            default:
                return !((j04) obj).f.a.isEmpty();
        }
    }
}
