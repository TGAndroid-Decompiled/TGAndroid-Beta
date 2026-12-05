package defpackage;

import org.telegram.tgnet.TLRPC;
public final class cfb implements fkc {
    public final byte a;
    public final dfb b;

    public cfb(dfb dfbVar, byte b) {
        this.a = b;
        this.b = dfbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        dfb dfbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                dfbVar.d(tL_messages_stickerSet);
                return;
            default:
                dfbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
