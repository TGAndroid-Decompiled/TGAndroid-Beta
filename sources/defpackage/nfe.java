package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;
public final class nfe implements Vector.TLDeserializer {
    public final byte a;

    public nfe(byte b) {
        this.a = b;
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        gsb gsbVar = null;
        TLObject tLObject = null;
        TLObject tLObject2 = null;
        TLObject tLObject3 = null;
        switch (this.a) {
            case 0:
                switch (i) {
                    case -1020528102:
                        gsbVar = gsb.attachMenuPeerTypeBotPM;
                        break;
                    case -247016673:
                        gsbVar = gsb.attachMenuPeerTypePM;
                        break;
                    case 84480319:
                        gsbVar = gsb.attachMenuPeerTypeChat;
                        break;
                    case 2080104188:
                        gsbVar = gsb.attachMenuPeerTypeBroadcast;
                        break;
                    case 2104224014:
                        gsbVar = gsb.attachMenuPeerTypeSameBotPM;
                        break;
                }
                if (gsbVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "AttachMenuPeerType", i, z);
                }
                return gsbVar;
            case 1:
                return yrb.a(inputSerializedData, i, z);
            case 2:
                return wsb.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return ooc.a(inputSerializedData, i, z);
            case 4:
                return a4d.a(inputSerializedData, i, z);
            case 5:
                return k2d.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TLRPC.ChatParticipant.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return u0c.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return g8c.a(inputSerializedData, i, z);
            case 9:
                return TLRPC.PhotoSize.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TLRPC.Document.TLdeserialize(inputSerializedData, i, z);
            case 11:
                int i2 = vmc.a;
                if (i != -1225711938) {
                    if (i == 1596792306) {
                        tLObject3 = new TLObject();
                    }
                } else {
                    tLObject3 = new TLObject();
                }
                return (vmc) TLObject.TLdeserialize("PremiumSubscriptionOption", tLObject3, inputSerializedData, i, z);
            case 12:
                return bxb.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TLRPC.InputMedia.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return y5c.a(inputSerializedData, i, z);
            case 15:
                return ddc.a(inputSerializedData, i, z);
            case 16:
                return qvc.a(inputSerializedData, i, z);
            case 17:
                return whc.a(inputSerializedData, i, z);
            case 18:
                return evc.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TLRPC.ReactionCount.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return cic.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return ntb.a(inputSerializedData, i, z);
            case 22:
                return TLRPC.Message.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return iuc.a(inputSerializedData, i, z);
            case 24:
                if (-50416996 != i) {
                    int i3 = huc.a;
                } else {
                    ?? tLObject4 = new TLObject();
                    tLObject4.keyword = new ArrayList<>();
                    tLObject2 = tLObject4;
                }
                return (huc) TLObject.TLdeserialize("stickerKeyword", tLObject2, inputSerializedData, i, z);
            case 25:
                return hmc.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TL_keyboard.KeyboardInlineButtonRow.TLdeserialize(inputSerializedData, i, z);
            case 27:
                if (2002815875 != i) {
                    int i4 = bdc.a;
                } else {
                    ?? tLObject5 = new TLObject();
                    tLObject5.buttons = new ArrayList<>();
                    tLObject = tLObject5;
                }
                return (bdc) TLObject.TLdeserialize("keyboardButtonRow", tLObject, inputSerializedData, i, z);
            case 28:
                return avc.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.TL_premiumGiftOption.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
