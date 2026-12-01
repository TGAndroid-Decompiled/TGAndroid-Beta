package defpackage;

import java.util.Map;
public final class tc3 implements fo8 {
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
                ru5 ru5Var = (ru5) obj;
                if (!ru5Var.b.equals("com.apple.iTunes") || !ru5Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
        }
    }
}
