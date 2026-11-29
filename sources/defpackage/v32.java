package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v32 implements a42 {
    public final byte a;
    public final TLRPC.User b;

    public v32(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override
    public final String run() {
        o98 f;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                f = o98.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                f = o98.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return yqb.k(sb, str, f);
    }
}
