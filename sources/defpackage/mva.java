package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mva implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final xa7 d;
    public final od2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public mva(TLRPC.Document document, int i, xa7 xa7Var, od2 od2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = xa7Var;
        this.e = od2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        od2 od2Var = this.e;
        xa7 xa7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                au3.q(i).a(og4.t(null, document), xa7Var, od2Var);
                og4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                au3.q(i).a(og4.t(null, document), xa7Var, od2Var);
                og4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
