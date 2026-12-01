package defpackage;

import org.telegram.tgnet.TLRPC;
public final class qcb implements phc {
    public final byte a;
    public final rcb b;

    public qcb(rcb rcbVar, byte b) {
        this.a = b;
        this.b = rcbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        rcb rcbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                rcbVar.d(tL_messages_stickerSet);
                return;
            default:
                rcbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
