package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ggb implements glc {
    public final byte a;
    public final hgb b;

    public ggb(hgb hgbVar, byte b) {
        this.a = b;
        this.b = hgbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        hgb hgbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                hgbVar.d(tL_messages_stickerSet);
                return;
            default:
                hgbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
