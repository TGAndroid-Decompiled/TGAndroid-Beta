package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cxa implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final db7 d;
    public final yd2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public cxa(TLRPC.Document document, int i, db7 db7Var, yd2 yd2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = db7Var;
        this.e = yd2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        yd2 yd2Var = this.e;
        db7 db7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                lt3.q(i).a(xf4.s(null, document), db7Var, yd2Var);
                xf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                lt3.q(i).a(xf4.s(null, document), db7Var, yd2Var);
                xf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
