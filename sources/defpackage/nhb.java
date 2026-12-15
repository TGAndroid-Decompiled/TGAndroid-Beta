package defpackage;

import org.telegram.tgnet.TLRPC;
public final class nhb implements qmc {
    public final byte a;
    public final ohb b;

    public nhb(ohb ohbVar, byte b) {
        this.a = b;
        this.b = ohbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ohb ohbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                ohbVar.d(tL_messages_stickerSet);
                return;
            default:
                ohbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
