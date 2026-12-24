package defpackage;

import org.telegram.tgnet.TLRPC;
public final class srb implements kyc {
    public final byte a;
    public final trb b;

    public srb(trb trbVar, byte b) {
        this.a = b;
        this.b = trbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        trb trbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                trbVar.d(tL_messages_stickerSet);
                return;
            default:
                trbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
