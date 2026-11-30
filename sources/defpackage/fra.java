package defpackage;

import org.telegram.tgnet.TLRPC;
public final class fra implements Runnable {
    public final byte a;
    public final TLRPC.Document b;
    public final int c;
    public final a77 d;
    public final fc2 e;
    public final TLRPC.TL_messages_stickerSet f;

    public fra(TLRPC.Document document, int i, a77 a77Var, fc2 fc2Var, TLRPC.TL_messages_stickerSet tL_messages_stickerSet, byte b) {
        this.a = b;
        this.b = document;
        this.c = i;
        this.d = a77Var;
        this.e = fc2Var;
        this.f = tL_messages_stickerSet;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = this.f;
        fc2 fc2Var = this.e;
        a77 a77Var = this.d;
        int i = this.c;
        TLRPC.Document document = this.b;
        switch (b) {
            case 0:
                yq3.q(i).a(zc4.s(null, document), a77Var, fc2Var);
                zc4.H(i).Y(document, tL_messages_stickerSet, 1, 1);
                return;
            default:
                yq3.q(i).a(zc4.s(null, document), a77Var, fc2Var);
                zc4.H(i).Y(document, tL_messages_stickerSet, 1, 1);
                return;
        }
    }
}
