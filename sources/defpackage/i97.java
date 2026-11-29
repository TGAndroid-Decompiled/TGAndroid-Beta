package defpackage;

import org.telegram.tgnet.TLRPC;
public final class i97 implements Runnable {
    public final byte a;
    public final ye7 b;
    public final TLRPC.User c;

    public i97(ye7 ye7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ye7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        ye7 ye7Var = this.b;
        switch (b) {
            case 0:
                ye7Var.g3(user, ye7Var.k1, true, null);
                return;
            case 1:
                ye7Var.h1.remove(Long.valueOf(user.id));
                return;
            default:
                ye7Var.getContactsController().a(user);
                return;
        }
    }
}
