package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ku1 implements Runnable {
    public final byte a;
    public final yu1 b;
    public final TLRPC.Chat c;

    public ku1(yu1 yu1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = yu1Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        yu1 yu1Var = this.b;
        switch (b) {
            case 0:
                p31.b0(yu1Var.a).Q(2131623990, 36, ue6.a0(null, null, 2131742381, chat.title)).k(true);
                return;
            case 1:
                yu1Var.n(chat);
                return;
            case 2:
                yu1Var.a(chat);
                return;
            default:
                yu1Var.a.Aa(chat);
                return;
        }
    }
}
