package defpackage;

import java.util.Map;
public final class je3 implements ks8 {
    public final byte a;

    @Override
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                if (((Map.Entry) obj).getKey() == null) {
                    return false;
                }
                return true;
            case 1:
                if (((String) obj) == null) {
                    return false;
                }
                return true;
            default:
                ay5 ay5Var = (ay5) obj;
                if (!ay5Var.b.equals("com.apple.iTunes") || !ay5Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
        }
    }
}
