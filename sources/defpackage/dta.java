package defpackage;

import org.telegram.tgnet.TLRPC;
public final class dta implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final u87 d;
    public final md2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public dta(TLRPC.Document document, int i, u87 u87Var, md2 md2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = u87Var;
        this.e = md2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        md2 md2Var = this.e;
        u87 u87Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                ns3.q(i).a(qe4.s(null, document), u87Var, md2Var);
                qe4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                ns3.q(i).a(qe4.s(null, document), u87Var, md2Var);
                qe4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
