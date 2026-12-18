package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nj7 implements Runnable {
    public final byte a;
    public final ep7 b;
    public final TLRPC.User c;

    public nj7(ep7 ep7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ep7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                ep7Var.f3(user, ep7Var.p1, true, null);
                return;
            case 1:
                ep7Var.m1.remove(Long.valueOf(user.id));
                return;
            default:
                ep7Var.getContactsController().a(user);
                return;
        }
    }
}
