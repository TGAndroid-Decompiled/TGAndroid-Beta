package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
public final class stb implements Vector.TLDeserializer {
    public final byte a;

    public stb(byte b) {
        this.a = b;
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 0:
                return TLRPC.TL_messages_searchCounter.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TLRPC.TL_dialogFilterSuggested.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TLRPC.TL_transcriptionModel.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TLRPC.TL_voipModel.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TL_toncenter.onrampProviderInfo.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TLRPC.TL_premiumGiftCodeOption.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TL_stars.TL_starsGiftOption.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_stars.TL_starsGiveawayOption.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TL_stars.TL_starsTopupOption.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.TL_recentStory.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TL_account.RequirementToContact.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_wallet.holderDc.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TLRPC.TL_transcriptionTimestamp.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TLRPC.TL_username.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TL_bots.BotInfo.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.TL_messageRange.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TLRPC.TL_channelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.Chat.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.TL_sendAsPeer.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.TL_sponsoredMessageReportOption.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.ChatParticipant.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.Reaction.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.ThemeSettings.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
