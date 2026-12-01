package defpackage;

import java.util.Map;
public final class tc3 implements go8 {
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
                qu5 qu5Var = (qu5) obj;
                if (!qu5Var.b.equals("com.apple.iTunes") || !qu5Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
        }
    }
}
