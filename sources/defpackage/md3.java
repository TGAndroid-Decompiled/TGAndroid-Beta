package defpackage;

import java.util.Map;
public final class md3 implements vo8 {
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
                lv5 lv5Var = (lv5) obj;
                if (!lv5Var.b.equals("com.apple.iTunes") || !lv5Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
        }
    }
}
