package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_communities;
public final class spb implements Vector.TLDeserializer {
    public final byte a;

    public spb(byte b) {
        this.a = b;
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 0:
                return TL_bots.BotInfo.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TLRPC.TL_messageRange.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TLRPC.TL_channelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TLRPC.Chat.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TLRPC.TL_sendAsPeer.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TLRPC.TL_sponsoredMessageReportOption.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TLRPC.ChatParticipant.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TLRPC.Reaction.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.ThemeSettings.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TL_communities.CommunityPeer.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TLRPC.TL_dcOption.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TLRPC.TL_peerBlocked.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TLRPC.TL_contact.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TLRPC.TL_contactStatus.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TLRPC.TL_importedContact.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TLRPC.TL_popularContact.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TLRPC.TL_sponsoredPeer.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLRPC.TL_topPeerCategoryPeers.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TLRPC.DocumentAttribute.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TLRPC.InputPeer.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.PhotoSize.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TLRPC.EmojiKeyword.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.TL_factCheck.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.TL_groupCallParticipantVideoSourceGroup.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.TL_help_country.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.TL_help_countryCode.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.TL_help_peerColorOption.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.Document.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.TL_premiumSubscriptionOption.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
