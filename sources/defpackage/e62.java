package defpackage;

import org.telegram.tgnet.TLRPC;
public final class e62 implements j62 {
    public final byte a;
    public final TLRPC.User b;

    public e62(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override
    public final String run() {
        an8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = an8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = an8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return bxb.k(sb, str, g);
    }
}
