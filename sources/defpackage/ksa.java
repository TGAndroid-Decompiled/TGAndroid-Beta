package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ksa implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final z77 d;
    public final yc2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public ksa(TLRPC.Document document, int i, z77 z77Var, yc2 yc2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = z77Var;
        this.e = yc2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        yc2 yc2Var = this.e;
        z77 z77Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                sr3.q(i).a(ud4.s(null, document), z77Var, yc2Var);
                ud4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                sr3.q(i).a(ud4.s(null, document), z77Var, yc2Var);
                ud4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
