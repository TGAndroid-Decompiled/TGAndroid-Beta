package defpackage;

import org.telegram.tgnet.TLRPC;
public final class bgb implements xkc {
    public final byte a;
    public final cgb b;

    public bgb(cgb cgbVar, byte b) {
        this.a = b;
        this.b = cgbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        cgb cgbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                cgbVar.d(tL_messages_stickerSet);
                return;
            default:
                cgbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
