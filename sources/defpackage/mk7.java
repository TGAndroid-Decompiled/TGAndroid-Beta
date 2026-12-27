package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mk7 implements Runnable {
    public final byte a;
    public final kq7 b;
    public final TLRPC.User c;

    public mk7(kq7 kq7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        kq7 kq7Var = this.b;
        switch (b) {
            case 0:
                kq7Var.k3(user, kq7Var.p1, true, null);
                return;
            case 1:
                kq7Var.m1.remove(Long.valueOf(user.id));
                return;
            default:
                kq7Var.getContactsController().a(user);
                return;
        }
    }
}
