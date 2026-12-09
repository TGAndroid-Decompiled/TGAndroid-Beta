package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gv1 implements Runnable {
    public final byte a;
    public final uv1 b;
    public final TLRPC.Chat c;

    public gv1(uv1 uv1Var, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = uv1Var;
        this.c = chat;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.c;
        uv1 uv1Var = this.b;
        switch (b) {
            case 0:
                m41.b0(uv1Var.a).Q(2131623990, 36, kh6.a0(null, null, 2131742327, chat.title)).k(true);
                return;
            case 1:
                uv1Var.l(chat);
                return;
            case 2:
                uv1Var.a(chat);
                return;
            default:
                uv1Var.a.Aa(chat);
                return;
        }
    }
}
