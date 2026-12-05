package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class eea implements RequestDelegate {
    public final TLRPC.TL_stickers_createStickerSet a;
    public final fea b;

    public eea(fea feaVar, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet) {
        this.b = feaVar;
        this.a = tL_stickers_createStickerSet;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        pl.e3(new bw8(this, tL_error, this.a, tLObject));
    }
}
