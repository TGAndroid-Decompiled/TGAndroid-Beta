package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hb7 implements Runnable {
    public final byte a;
    public final yg7 b;
    public final TLRPC.User c;

    public hb7(yg7 yg7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = yg7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        yg7 yg7Var = this.b;
        switch (b) {
            case 0:
                yg7Var.e3(user, yg7Var.k1, true, null);
                return;
            case 1:
                yg7Var.h1.remove(Long.valueOf(user.id));
                return;
            default:
                yg7Var.getContactsController().a(user);
                return;
        }
    }
}
