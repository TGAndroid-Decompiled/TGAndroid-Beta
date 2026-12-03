package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ndb implements qic {
    public final byte a;
    public final odb b;

    public ndb(odb odbVar, byte b) {
        this.a = b;
        this.b = odbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        odb odbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                odbVar.d(tL_messages_stickerSet);
                return;
            default:
                odbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
