package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dta implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final t87 d;
    public final ld2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public dta(TLRPC.Document document, int i, t87 t87Var, ld2 ld2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = t87Var;
        this.e = ld2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        ld2 ld2Var = this.e;
        t87 t87Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                ms3.q(i).a(qe4.s(null, document), t87Var, ld2Var);
                qe4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                ms3.q(i).a(qe4.s(null, document), t87Var, ld2Var);
                qe4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
