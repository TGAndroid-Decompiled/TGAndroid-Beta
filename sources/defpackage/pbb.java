package defpackage;

import org.telegram.tgnet.TLRPC;
public final class pbb implements ngc {
    public final byte a;
    public final rbb b;

    public pbb(rbb rbbVar, byte b) {
        this.a = b;
        this.b = rbbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rbb rbbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                rbbVar.d(tL_messages_stickerSet);
                return;
            default:
                rbbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
