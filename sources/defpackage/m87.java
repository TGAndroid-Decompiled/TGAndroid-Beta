package defpackage;

import org.telegram.tgnet.TLRPC;
public final class m87 implements Runnable {
    public final byte a;
    public final ce7 b;
    public final TLRPC.User c;

    public m87(ce7 ce7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        ce7 ce7Var = this.b;
        switch (b) {
            case 0:
                ce7Var.f3(user, ce7Var.k1, true, null);
                return;
            case 1:
                ce7Var.h1.remove(Long.valueOf(user.id));
                return;
            default:
                ce7Var.getContactsController().a(user);
                return;
        }
    }
}
