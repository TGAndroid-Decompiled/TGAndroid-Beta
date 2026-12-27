package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lrb implements qhe {
    public final byte a;
    public final mrb b;

    public lrb(mrb mrbVar, byte b) {
        this.a = b;
        this.b = mrbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mrb mrbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                mrbVar.d(tL_messages_stickerSet);
                return;
            default:
                mrbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
