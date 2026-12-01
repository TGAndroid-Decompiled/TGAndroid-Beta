package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ica implements RequestDelegate {
    public final TLRPC.TL_stickers_createStickerSet a;
    public final jca b;

    public ica(jca jcaVar, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet) {
        this.b = jcaVar;
        this.a = tL_stickers_createStickerSet;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        gl.d3(new eu8(this, tL_error, this.a, tLObject));
    }
}
