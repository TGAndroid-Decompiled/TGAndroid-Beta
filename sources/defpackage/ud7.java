package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ud7 implements Runnable {
    public final byte a;
    public final lj7 b;
    public final TLRPC.User c;

    public ud7(lj7 lj7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        lj7 lj7Var = this.b;
        switch (b) {
            case 0:
                lj7Var.f3(user, lj7Var.m1, true, null);
                return;
            case 1:
                lj7Var.j1.remove(Long.valueOf(user.id));
                return;
            default:
                lj7Var.getContactsController().a(user);
                return;
        }
    }
}
