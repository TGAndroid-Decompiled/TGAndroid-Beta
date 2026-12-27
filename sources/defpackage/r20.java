package defpackage;

import java.util.Map;
public final class r20 implements n09 {
    public final byte a;

    public r20(byte b) {
        this.a = b;
    }

    @Override
    public final boolean apply(Object obj) {
        switch (this.a) {
            case 0:
                return !((s20) obj).a.m;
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
                if (((se4) obj).b == null) {
                    return false;
                }
                return true;
            case 4:
                if (((se4) obj).c == null) {
                    return false;
                }
                return true;
            case 5:
                e46 e46Var = (e46) obj;
                if (!e46Var.b.equals("com.apple.iTunes") || !e46Var.c.equals("iTunSMPB")) {
                    return false;
                }
                return true;
            case 6:
                return hyg.a(((m14) obj).a, new r20((byte) 9));
            case 7:
                return hyg.a(((m14) obj).a, new r20((byte) 8));
            case 8:
                return !((l14) obj).f.b.isEmpty();
            default:
                return !((l14) obj).f.a.isEmpty();
        }
    }
}
