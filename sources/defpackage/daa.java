package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class daa implements RequestDelegate {
    public final TLRPC.TL_stickers_createStickerSet a;
    public final eaa b;

    public daa(eaa eaaVar, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet) {
        this.b = eaaVar;
        this.a = tL_stickers_createStickerSet;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        hm.c3(new as8(this, tL_error, this.a, tLObject));
    }
}
