package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gd7 implements Runnable {
    public final byte a;
    public final xi7 b;
    public final TLRPC.User c;

    public gd7(xi7 xi7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = xi7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        xi7 xi7Var = this.b;
        switch (b) {
            case 0:
                xi7Var.f3(user, xi7Var.m1, true, null);
                return;
            case 1:
                xi7Var.j1.remove(Long.valueOf(user.id));
                return;
            default:
                xi7Var.getContactsController().a(user);
                return;
        }
    }
}
