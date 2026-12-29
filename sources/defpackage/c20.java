package defpackage;

import java.util.Map;
public final class c20 implements ut8 {
    public final byte a;

    public c20(byte b) {
        this.a = b;
    }

    @Override
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                return !((d20) obj).a.m;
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
                if (((eb4) obj).b == null) {
                    return false;
                }
                return true;
            case 4:
                if (((eb4) obj).c == null) {
                    return false;
                }
                return true;
            case 5:
                ry5 ry5Var = (ry5) obj;
                if (!ry5Var.b.equals("com.apple.iTunes") || !ry5Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
            case 6:
                return gth.a(((ly3) obj).a, new c20((byte) 9));
            case 7:
                return gth.a(((ly3) obj).a, new c20((byte) 8));
            case 8:
                return !((ky3) obj).f.b.isEmpty();
            default:
                return !((ky3) obj).f.a.isEmpty();
        }
    }
}
