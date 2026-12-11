package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uc7 implements Runnable {
    public final byte a;
    public final li7 b;
    public final TLRPC.User c;

    public uc7(li7 li7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = li7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        li7 li7Var = this.b;
        switch (b) {
            case 0:
                li7Var.f3(user, li7Var.m1, true, null);
                return;
            case 1:
                li7Var.j1.remove(Long.valueOf(user.id));
                return;
            default:
                li7Var.getContactsController().a(user);
                return;
        }
    }
}
