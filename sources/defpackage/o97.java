package defpackage;

import org.telegram.tgnet.TLRPC;
public final class o97 implements Runnable {
    public final byte a;
    public final ef7 b;
    public final TLRPC.User c;

    public o97(ef7 ef7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ef7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        ef7 ef7Var = this.b;
        switch (b) {
            case 0:
                ef7Var.f3(user, ef7Var.k1, true, null);
                return;
            case 1:
                ef7Var.h1.remove(Long.valueOf(user.id));
                return;
            default:
                ef7Var.getContactsController().a(user);
                return;
        }
    }
}
