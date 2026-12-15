package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class a05 implements smc {
    public final byte a;
    public final zmc b;

    public a05(zmc zmcVar, byte b) {
        this.a = b;
        this.b = zmcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        zmc zmcVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftupgradeattributes != null) {
                    zmcVar.a(stargiftupgradeattributes.attributes);
                    return;
                } else {
                    zmcVar.a(null);
                    return;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets) {
                    zmcVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    return;
                } else {
                    zmcVar.a(new ArrayList());
                    return;
                }
        }
    }
}
