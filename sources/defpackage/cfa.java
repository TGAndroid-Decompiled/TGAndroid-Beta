package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cfa implements RequestDelegate {
    public final TLRPC.TL_stickers_createStickerSet a;
    public final dfa b;

    public cfa(dfa dfaVar, TLRPC.TL_stickers_createStickerSet tL_stickers_createStickerSet) {
        this.b = dfaVar;
        this.a = tL_stickers_createStickerSet;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        am.f3(new ex8(this, tL_error, this.a, tLObject, (byte) 19));
    }
}
