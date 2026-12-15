package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rd7 implements Runnable {
    public final byte a;
    public final ij7 b;
    public final TLRPC.User c;

    public rd7(ij7 ij7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ij7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        ij7 ij7Var = this.b;
        switch (b) {
            case 0:
                ij7Var.f3(user, ij7Var.m1, true, null);
                return;
            case 1:
                ij7Var.j1.remove(Long.valueOf(user.id));
                return;
            default:
                ij7Var.getContactsController().a(user);
                return;
        }
    }
}
