package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class f55 implements vwc {
    public final byte a;
    public final cxc b;

    public f55(cxc cxcVar, byte b) {
        this.a = b;
        this.b = cxcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftupgradeattributes != null) {
                    cxcVar.a(stargiftupgradeattributes.attributes);
                    return;
                } else {
                    cxcVar.a(null);
                    return;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets) {
                    cxcVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    return;
                } else {
                    cxcVar.a(new ArrayList());
                    return;
                }
        }
    }
}
