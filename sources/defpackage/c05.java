package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class c05 implements vmc {
    public final byte a;
    public final cnc b;

    public c05(cnc cncVar, byte b) {
        this.a = b;
        this.b = cncVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftupgradeattributes != null) {
                    cncVar.a(stargiftupgradeattributes.attributes);
                    return;
                } else {
                    cncVar.a(null);
                    return;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets) {
                    cncVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    return;
                } else {
                    cncVar.a(new ArrayList());
                    return;
                }
        }
    }
}
