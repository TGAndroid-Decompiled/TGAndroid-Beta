package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class pea implements RequestDelegate {
    public final TLRPC.TL_stickers_createStickerSet a;
    public final qea b;

    public pea(qea qeaVar, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet) {
        this.b = qeaVar;
        this.a = tL_stickers_createStickerSet;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        ul.e3(new iw8(this, tL_error, this.a, tLObject, (byte) 19));
    }
}
