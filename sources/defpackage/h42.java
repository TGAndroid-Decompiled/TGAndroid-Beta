package defpackage;

import org.telegram.tgnet.TLRPC;
public final class h42 implements m42 {
    public final byte a;
    public final TLRPC.User b;

    public h42(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override
    public final String run() {
        sf8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = sf8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = sf8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return c4c.k(sb, str, g);
    }
}
