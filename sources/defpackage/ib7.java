package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ib7 implements Runnable {
    public final byte a;
    public final zg7 b;
    public final TLRPC.User c;

    public ib7(zg7 zg7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = zg7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        zg7 zg7Var = this.b;
        switch (b) {
            case 0:
                zg7Var.e3(user, zg7Var.k1, true, null);
                return;
            case 1:
                zg7Var.h1.remove(Long.valueOf(user.id));
                return;
            default:
                zg7Var.getContactsController().a(user);
                return;
        }
    }
}
