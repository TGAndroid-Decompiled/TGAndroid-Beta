package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tcb implements shc {
    public final byte a;
    public final ucb b;

    public tcb(ucb ucbVar, byte b) {
        this.a = b;
        this.b = ucbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        ucb ucbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                ucbVar.d(tL_messages_stickerSet);
                return;
            default:
                ucbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
