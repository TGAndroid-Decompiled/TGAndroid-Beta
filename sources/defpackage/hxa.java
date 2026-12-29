package defpackage;

import org.telegram.tgnet.TLRPC;
public final class hxa implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final dc7 d;
    public final pd2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public hxa(TLRPC.Document document, int i, dc7 dc7Var, pd2 pd2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = dc7Var;
        this.e = pd2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        pd2 pd2Var = this.e;
        dc7 dc7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                bu3.q(i).a(pg4.t(null, document), dc7Var, pd2Var);
                pg4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                bu3.q(i).a(pg4.t(null, document), dc7Var, pd2Var);
                pg4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
