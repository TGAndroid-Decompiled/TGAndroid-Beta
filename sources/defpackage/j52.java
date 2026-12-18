package defpackage;

import org.telegram.tgnet.TLRPC;
public final class j52 implements o52 {
    public final byte a;
    public final TLRPC.User b;

    public j52(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override
    public final String run() {
        om8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = om8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = om8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return cyb.i(sb, str, g);
    }
}
