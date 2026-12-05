package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pua implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final e97 d;
    public final ld2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public pua(TLRPC.Document document, int i, e97 e97Var, ld2 ld2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = e97Var;
        this.e = ld2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        ld2 ld2Var = this.e;
        e97 e97Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                os3.q(i).a(ze4.s(null, document), e97Var, ld2Var);
                ze4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                os3.q(i).a(ze4.s(null, document), e97Var, ld2Var);
                ze4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
