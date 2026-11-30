package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class gw4 implements zec {
    public final byte a;
    public final gfc b;

    public gw4(gfc gfcVar, byte b) {
        this.a = b;
        this.b = gfcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftupgradeattributes != null) {
                    gfcVar.a(stargiftupgradeattributes.attributes);
                    return;
                } else {
                    gfcVar.a(null);
                    return;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets) {
                    gfcVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    return;
                } else {
                    gfcVar.a(new ArrayList());
                    return;
                }
        }
    }
}
