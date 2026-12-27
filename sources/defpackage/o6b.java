package defpackage;

import org.telegram.tgnet.TLRPC;
public final class o6b implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final vh7 d;
    public final wf2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public o6b(TLRPC.Document document, int i, vh7 vh7Var, wf2 wf2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = vh7Var;
        this.e = wf2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        wf2 wf2Var = this.e;
        vh7 vh7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                cx3.q(i).a(hk4.t(null, document), vh7Var, wf2Var);
                hk4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                cx3.q(i).a(hk4.t(null, document), vh7Var, wf2Var);
                hk4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
