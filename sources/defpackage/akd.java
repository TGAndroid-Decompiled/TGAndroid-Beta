package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_communities;
public final class akd implements Vector.TLDeserializer {
    public final byte a;

    public akd(byte b) {
        this.a = b;
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        TLObject tLObject2 = null;
        l3c l3cVar = null;
        TLObject tLObject3 = null;
        TLObject tLObject4 = null;
        TLObject tLObject5 = null;
        TLObject tLObject6 = null;
        m1c m1cVar = null;
        switch (this.a) {
            case 0:
                if (-103410961 != i) {
                    int i2 = tqc.a;
                } else {
                    tLObject = new TLObject();
                }
                return (tqc) TLObject.TLdeserialize("wallet.holderDc", tLObject, inputSerializedData, i, z);
            case 1:
                switch (i) {
                    case -1020528102:
                        m1cVar = m1c.attachMenuPeerTypeBotPM;
                        break;
                    case -247016673:
                        m1cVar = m1c.attachMenuPeerTypePM;
                        break;
                    case 84480319:
                        m1cVar = m1c.attachMenuPeerTypeChat;
                        break;
                    case 2080104188:
                        m1cVar = m1c.attachMenuPeerTypeBroadcast;
                        break;
                    case 2104224014:
                        m1cVar = m1c.attachMenuPeerTypeSameBotPM;
                        break;
                }
                if (m1cVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "AttachMenuPeerType", i, z);
                }
                return m1cVar;
            case 2:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 3:
                if (1165423600 != i) {
                    int i3 = k1c.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (k1c) TLObject.TLdeserialize("attachMenuBotIconColor", tLObject6, inputSerializedData, i, z);
            case 4:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TLRPC.TL_transcriptionTimestamp.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return cgc.a(inputSerializedData, i, z);
            case 9:
                return TL_bots.BotInfo.TLdeserialize(inputSerializedData, i, z);
            case 10:
                if (182649427 != i) {
                    int i4 = y5c.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (y5c) TLObject.TLdeserialize("messageRange", tLObject5, inputSerializedData, i, z);
            case 11:
                return TLRPC.Chat.TLdeserialize(inputSerializedData, i, z);
            case 12:
                if (-1206095820 != i) {
                    int i5 = s8c.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (s8c) TLObject.TLdeserialize("sendAsPeer", tLObject4, inputSerializedData, i, z);
            case 13:
                return TLRPC.ChatParticipant.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TLRPC.ThemeSettings.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TL_communities.CommunityPeer.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TLRPC.TL_dcOption.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TLRPC.TL_importedContact.TLdeserialize(inputSerializedData, i, z);
            case 18:
                if (1558266229 != i) {
                    int i6 = y6c.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (y6c) TLObject.TLdeserialize("popularContact", tLObject3, inputSerializedData, i, z);
            case 19:
                return TLRPC.DocumentAttribute.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TLRPC.InputPeer.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.PhotoSize.TLdeserialize(inputSerializedData, i, z);
            case 22:
                if (-592373577 != i) {
                    int i7 = l3c.a;
                } else {
                    l3cVar = new l3c();
                }
                return (l3c) TLObject.TLdeserialize("groupCallParticipantVideoSourceGroup", l3cVar, inputSerializedData, i, z);
            case 23:
                return TLRPC.TL_help_countryCode.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.Document.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.TL_premiumSubscriptionOption.TLdeserialize(inputSerializedData, i, z);
            case 26:
                if (-7173643 != i) {
                    int i8 = p9c.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (p9c) TLObject.TLdeserialize("timezone", tLObject2, inputSerializedData, i, z);
            case 27:
                return TLRPC.InputMedia.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.InputDocument.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.InputUser.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
