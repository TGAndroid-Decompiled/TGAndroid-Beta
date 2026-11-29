package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class bx4 implements kfc {
    public final byte a;
    public final rfc b;

    public bx4(rfc rfcVar, byte b) {
        this.a = b;
        this.b = rfcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftupgradeattributes != null) {
                    rfcVar.a(stargiftupgradeattributes.attributes);
                    return;
                } else {
                    rfcVar.a(null);
                    return;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets) {
                    rfcVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    return;
                } else {
                    rfcVar.a(new ArrayList());
                    return;
                }
        }
    }
}
