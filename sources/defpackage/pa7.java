package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pa7 implements Runnable {
    public final byte a;
    public final fg7 b;
    public final TLRPC.User c;

    public pa7(fg7 fg7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = fg7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        fg7 fg7Var = this.b;
        switch (b) {
            case 0:
                fg7Var.f3(user, fg7Var.k1, true, null);
                return;
            case 1:
                fg7Var.h1.remove(Long.valueOf(user.id));
                return;
            default:
                fg7Var.getContactsController().a(user);
                return;
        }
    }
}
