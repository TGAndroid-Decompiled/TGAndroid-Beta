package defpackage;

import org.telegram.tgnet.TLRPC;
public final class ucb implements vhc {
    public final byte a;
    public final vcb b;

    public ucb(vcb vcbVar, byte b) {
        this.a = b;
        this.b = vcbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        vcb vcbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                vcbVar.d(tL_messages_stickerSet);
                return;
            default:
                vcbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
