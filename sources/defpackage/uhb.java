package defpackage;

import org.telegram.tgnet.TLRPC;
public final class uhb implements xmc {
    public final byte a;
    public final vhb b;

    public uhb(vhb vhbVar, byte b) {
        this.a = b;
        this.b = vhbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vhb vhbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                vhbVar.d(tL_messages_stickerSet);
                return;
            default:
                vhbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
