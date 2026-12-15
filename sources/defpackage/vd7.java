package defpackage;

import org.telegram.tgnet.TLRPC;
public final class vd7 implements Runnable {
    public final byte a;
    public final mj7 b;
    public final TLRPC.User c;

    public vd7(mj7 mj7Var, TLRPC.User user, byte b) {
        this.a = b;
        this.b = mj7Var;
        this.c = user;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.User user = this.c;
        mj7 mj7Var = this.b;
        switch (b) {
            case 0:
                mj7Var.f3(user, mj7Var.m1, true, null);
                return;
            case 1:
                mj7Var.j1.remove(Long.valueOf(user.id));
                return;
            default:
                mj7Var.getContactsController().a(user);
                return;
        }
    }
}
