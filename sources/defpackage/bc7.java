package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bc7 implements Runnable {
    public final byte a;
    public final qh7 b;
    public final TLRPC.User c;

    public bc7(qh7 qh7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = qh7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                qh7Var.f3(user, qh7Var.m1, true, null);
                return;
            case 1:
                qh7Var.j1.remove(Long.valueOf(user.id));
                return;
            default:
                qh7Var.getContactsController().a(user);
                return;
        }
    }
}
