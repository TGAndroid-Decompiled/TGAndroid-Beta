package defpackage;

import org.telegram.tgnet.TLRPC;
public final class lfb implements mkc {
    public final byte a;
    public final mfb b;

    public lfb(mfb mfbVar, byte b) {
        this.a = b;
        this.b = mfbVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        mfb mfbVar = this.b;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
        switch (b) {
            case 0:
                mfbVar.d(tL_messages_stickerSet);
                return;
            default:
                mfbVar.b(tL_messages_stickerSet);
                return;
        }
    }
}
