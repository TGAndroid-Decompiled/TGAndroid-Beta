package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class bx4 implements ggc {
    public final byte a;
    public final ngc b;

    public bx4(ngc ngcVar, byte b) {
        this.a = b;
        this.b = ngcVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftupgradeattributes != null) {
                    ngcVar.a(stargiftupgradeattributes.attributes);
                    return;
                } else {
                    ngcVar.a(null);
                    return;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets) {
                    ngcVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    return;
                } else {
                    ngcVar.a(new ArrayList());
                    return;
                }
        }
    }
}
