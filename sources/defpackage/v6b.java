package defpackage;

import org.telegram.tgnet.TLRPC;
public final class v6b implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final fi7 d;
    public final eg2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public v6b(TLRPC.Document document, int i, fi7 fi7Var, eg2 eg2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = fi7Var;
        this.e = eg2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        eg2 eg2Var = this.e;
        fi7 fi7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                ix3.q(i).a(ok4.t(null, document), fi7Var, eg2Var);
                ok4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                ix3.q(i).a(ok4.t(null, document), fi7Var, eg2Var);
                ok4.I(i).a0(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
