package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tb7 implements Runnable {
    public final byte a;
    public final kh7 b;
    public final TLRPC.User c;

    public tb7(kh7 kh7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        kh7 kh7Var = this.b;
        switch (b) {
            case 0:
                kh7Var.f3(user, kh7Var.m1, true, null);
                return;
            case 1:
                kh7Var.j1.remove(Long.valueOf(user.id));
                return;
            default:
                kh7Var.getContactsController().a(user);
                return;
        }
    }
}
