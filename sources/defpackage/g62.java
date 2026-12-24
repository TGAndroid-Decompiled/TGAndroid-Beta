package defpackage;

import org.telegram.tgnet.TLRPC;
public final class g62 implements l62 {
    public final byte a;
    public final TLRPC.User b;

    public g62(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override
    public final String run() {
        ao8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = ao8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = ao8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return xyb.j(sb, str, g);
    }
}
