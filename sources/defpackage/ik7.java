package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ik7 implements Runnable {
    public final byte a;
    public final cq7 b;
    public final TLRPC.User c;

    public ik7(cq7 cq7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cq7Var.k3(user, cq7Var.p1, true, null);
                return;
            case 1:
                cq7Var.m1.remove(Long.valueOf(user.id));
                return;
            default:
                cq7Var.getContactsController().a(user);
                return;
        }
    }
}
