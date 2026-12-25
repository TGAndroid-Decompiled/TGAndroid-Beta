package defpackage;

import org.telegram.tgnet.TLRPC;
public final class tqb implements cxc {
    public final byte a;
    public final uqb b;

    public tqb(uqb uqbVar, byte b) {
        this.a = b;
        this.b = uqbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        uqb uqbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                uqbVar.d(tL_messages_stickerSet);
                return;
            default:
                uqbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
