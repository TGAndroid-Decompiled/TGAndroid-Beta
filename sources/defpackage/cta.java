package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cta implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final s87 d;
    public final ld2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public cta(TLRPC.Document document, int i, s87 s87Var, ld2 ld2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = s87Var;
        this.e = ld2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        ld2 ld2Var = this.e;
        s87 s87Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                ms3.q(i).a(pe4.s(null, document), s87Var, ld2Var);
                pe4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                ms3.q(i).a(pe4.s(null, document), s87Var, ld2Var);
                pe4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
