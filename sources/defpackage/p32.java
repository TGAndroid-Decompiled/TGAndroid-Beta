package defpackage;

import org.telegram.tgnet.TLRPC;
public final class p32 implements u32 {
    public final byte a;
    public final TLRPC.User b;

    public p32(TLRPC.User user, byte b) {
        this.a = b;
        this.b = user;
    }

    @Override
    public final String run() {
        ob8 f;
        StringBuilder sb;
        String str;
        byte b = this.a;
        TLRPC.User user = this.b;
        switch (b) {
            case 0:
                f = ob8.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
            default:
                f = ob8.f();
                sb = new StringBuilder("+");
                str = user.phone;
                break;
        }
        return nsb.l(sb, str, f);
    }
}
