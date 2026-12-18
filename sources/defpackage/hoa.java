package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class hoa implements RequestDelegate {
    public final TLRPC.TL_stickers_createStickerSet a;
    public final ioa b;

    public hoa(ioa ioaVar, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet) {
        this.b = ioaVar;
        this.a = tL_stickers_createStickerSet;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        cm.f3(new y49((Object) this, (Object) tL_error, (Object) this.a, (Object) tLObject, false, (byte) 21));
    }
}
