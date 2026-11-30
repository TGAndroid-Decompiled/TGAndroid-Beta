package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class eba implements RequestDelegate {
    public final TLRPC.TL_stickers_createStickerSet a;
    public final fba b;

    public eba(fba fbaVar, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet) {
        this.b = fbaVar;
        this.a = tL_stickers_createStickerSet;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hl.d3(new at8(this, tL_error, this.a, tLObject));
    }
}
