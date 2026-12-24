package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
public final class h55 implements dyc {
    public final byte a;
    public final kyc b;

    public h55(kyc kycVar, byte b) {
        this.a = b;
        this.b = kycVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        byte b = this.a;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                TL_stars.starGiftUpgradeAttributes stargiftupgradeattributes = (TL_stars.starGiftUpgradeAttributes) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (stargiftupgradeattributes != null) {
                    kycVar.a(stargiftupgradeattributes.attributes);
                    return;
                } else {
                    kycVar.a(null);
                    return;
                }
            default:
                TLRPC.messages_FoundStickerSets messages_foundstickersets = (TLRPC.messages_FoundStickerSets) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (messages_foundstickersets instanceof TLRPC.TL_messages_foundStickerSets) {
                    kycVar.a(((TLRPC.TL_messages_foundStickerSets) messages_foundstickersets).sets);
                    return;
                } else {
                    kycVar.a(new ArrayList());
                    return;
                }
        }
    }
}
