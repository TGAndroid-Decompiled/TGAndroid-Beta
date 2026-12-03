package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c42 implements h42 {
    public final byte a;
    public final TLRPC.User b;

    public c42(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override
    public final String run() {
        fc8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = fc8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = fc8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return utb.k(sb, str, g);
    }
}
