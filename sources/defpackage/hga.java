package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hga implements RequestDelegate {
    public final TLRPC.TL_stickers_createStickerSet a;
    public final iga b;

    public hga(iga igaVar, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet) {
        this.b = igaVar;
        this.a = tL_stickers_createStickerSet;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.f3(new cy8(this, tL_error, this.a, tLObject));
    }
}
