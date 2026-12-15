package defpackage;

import java.util.Map;
public final class je3 implements ms8 {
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
                cy5 cy5Var = (cy5) obj;
                if (!cy5Var.b.equals("com.apple.iTunes") || !cy5Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
        }
    }
}
