package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uva implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final pa7 d;
    public final vd2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public uva(TLRPC.Document document, int i, pa7 pa7Var, vd2 vd2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = pa7Var;
        this.e = vd2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        vd2 vd2Var = this.e;
        pa7 pa7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                ws3.q(i).a(hf4.s(null, document), pa7Var, vd2Var);
                hf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                ws3.q(i).a(hf4.s(null, document), pa7Var, vd2Var);
                hf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
