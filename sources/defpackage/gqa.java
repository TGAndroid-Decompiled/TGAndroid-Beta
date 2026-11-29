package defpackage;

import org.telegram.tgnet.TLRPC;
public final class gqa implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final s67 d;
    public final bd2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public gqa(TLRPC.Document document, int i, s67 s67Var, bd2 bd2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = s67Var;
        this.e = bd2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        bd2 bd2Var = this.e;
        s67 s67Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                sr3.q(i).a(ad4.r(null, document), s67Var, bd2Var);
                ad4.G(i).X(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                sr3.q(i).a(ad4.r(null, document), s67Var, bd2Var);
                ad4.G(i).X(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
