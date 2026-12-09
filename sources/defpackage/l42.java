package defpackage;

import org.telegram.tgnet.TLRPC;
public final class l42 implements q42 {
    public final byte a;
    public final TLRPC.User b;

    public l42(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override
    public final String run() {
        ze8 g;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                g = ze8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                g = ze8.g();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return kwb.k(sb, str, g);
    }
}
