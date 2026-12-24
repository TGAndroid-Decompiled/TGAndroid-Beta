package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_stickers_createStickerSet;
public final class jia implements RequestDelegate {
    public final TLMethod_stickers_createStickerSet a;
    public final kia b;

    public jia(kia kiaVar, TLMethod_stickers_createStickerSet tLMethod_stickers_createStickerSet) {
        this.b = kiaVar;
        this.a = tLMethod_stickers_createStickerSet;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        bm.g3(new zz8(this, tL_error, this.a, tLObject));
    }
}
