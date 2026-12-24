package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bza implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final fc7 d;
    public final yd2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public bza(TLRPC.Document document, int i, fc7 fc7Var, yd2 yd2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = fc7Var;
        this.e = yd2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        yd2 yd2Var = this.e;
        fc7 fc7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                ot3.q(i).a(uf4.t(null, document), fc7Var, yd2Var);
                uf4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                ot3.q(i).a(uf4.t(null, document), fc7Var, yd2Var);
                uf4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
