package defpackage;

import org.telegram.tgnet.TLRPC;
public final class rpb implements yvc {
    public final byte a;
    public final spb b;

    public rpb(spb spbVar, byte b) {
        this.a = b;
        this.b = spbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        spb spbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                spbVar.d(tL_messages_stickerSet);
                return;
            default:
                spbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
