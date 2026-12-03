package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ib7 implements Runnable {
    public final byte a;
    public final ah7 b;
    public final TLRPC.User c;

    public ib7(ah7 ah7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ah7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        ah7 ah7Var = this.b;
        switch (b) {
            case 0:
                ah7Var.f3(user, ah7Var.m1, true, null);
                return;
            case 1:
                ah7Var.j1.remove(Long.valueOf(user.id));
                return;
            default:
                ah7Var.getContactsController().a(user);
                return;
        }
    }
}
