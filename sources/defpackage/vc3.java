package defpackage;

import java.util.Map;
public final class vc3 implements bm8 {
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
                lt5 lt5Var = (lt5) obj;
                if (!lt5Var.b.equals("com.apple.iTunes") || !lt5Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
        }
    }
}
