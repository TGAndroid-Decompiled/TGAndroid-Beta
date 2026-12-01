package defpackage;

import org.telegram.tgnet.TLRPC;
public final class jsa implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final a87 d;
    public final yc2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public jsa(TLRPC.Document document, int i, a87 a87Var, yc2 yc2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = a87Var;
        this.e = yc2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        yc2 yc2Var = this.e;
        a87 a87Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                tr3.q(i).a(vd4.s(null, document), a87Var, yc2Var);
                vd4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                tr3.q(i).a(vd4.s(null, document), a87Var, yc2Var);
                vd4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
