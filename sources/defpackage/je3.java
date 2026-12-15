package defpackage;

import java.util.Map;
public final class je3 implements gs8 {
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
                xx5 xx5Var = (xx5) obj;
                if (!xx5Var.b.equals("com.apple.iTunes") || !xx5Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
        }
    }
}
