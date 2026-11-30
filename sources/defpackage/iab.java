package defpackage;

import org.telegram.tgnet.TLRPC;
public final class iab implements gfc {
    public final byte a;
    public final jab b;

    public iab(jab jabVar, byte b) {
        this.a = b;
        this.b = jabVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        jab jabVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                jabVar.d(tL_messages_stickerSet);
                return;
            default:
                jabVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
