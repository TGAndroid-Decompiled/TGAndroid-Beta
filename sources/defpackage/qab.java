package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qab implements rfc {
    public final byte a;
    public final rab b;

    public qab(rab rabVar, byte b) {
        this.a = b;
        this.b = rabVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rab rabVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                rabVar.d(tL_messages_stickerSet);
                return;
            default:
                rabVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
