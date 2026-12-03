package defpackage;

import org.telegram.tgnet.TLRPC;
public final class mdb implements pic {
    public final byte a;
    public final ndb b;

    public mdb(ndb ndbVar, byte b) {
        this.a = b;
        this.b = ndbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ndb ndbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                ndbVar.d(tL_messages_stickerSet);
                return;
            default:
                ndbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
