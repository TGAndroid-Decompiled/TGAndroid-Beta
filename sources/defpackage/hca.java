package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hca implements RequestDelegate {
    public final TLRPC.TL_stickers_createStickerSet a;
    public final ica b;

    public hca(ica icaVar, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet) {
        this.b = icaVar;
        this.a = tL_stickers_createStickerSet;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new du8(this, tL_error, this.a, tLObject));
    }
}
