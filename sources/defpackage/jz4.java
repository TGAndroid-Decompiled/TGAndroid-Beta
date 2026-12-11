package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class jz4 implements qkc {
    public final byte a;
    public final xkc b;

    public jz4(xkc xkcVar, byte b) {
        this.a = b;
        this.b = xkcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftupgradeattributes != null) {
                    xkcVar.a(stargiftupgradeattributes.attributes);
                    return;
                } else {
                    xkcVar.a(null);
                    return;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets) {
                    xkcVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    return;
                } else {
                    xkcVar.a(new ArrayList());
                    return;
                }
        }
    }
}
