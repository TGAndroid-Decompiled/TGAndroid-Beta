package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ova implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final ca7 d;
    public final td2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public ova(TLRPC.Document document, int i, ca7 ca7Var, td2 td2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = ca7Var;
        this.e = td2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        td2 td2Var = this.e;
        ca7 ca7Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                us3.q(i).a(gf4.s(null, document), ca7Var, td2Var);
                gf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                us3.q(i).a(gf4.s(null, document), ca7Var, td2Var);
                gf4.H(i).Z(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
