package defpackage;

import java.util.Map;
public final class nd3 implements vo8 {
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
                mv5 mv5Var = (mv5) obj;
                if (!mv5Var.b.equals("com.apple.iTunes") || !mv5Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
        }
    }
}
