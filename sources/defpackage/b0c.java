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
public final class b0c implements Vector.TLDeserializer {
    public final byte a;

    public b0c(byte b) {
        this.a = b;
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 1:
                return TLRPC.TL_contactStatus.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TLRPC.TL_langPackLanguage.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TLRPC.TL_factCheck.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TLRPC.TL_readParticipantDate.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TLRPC.TL_messages_searchCounter.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TLRPC.TL_dialogFilterSuggested.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TLRPC.TL_transcriptionModel.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TLRPC.TL_voipModel.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TL_toncenter.onrampProviderInfo.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TLRPC.TL_premiumGiftCodeOption.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_stars.TL_starsGiftOption.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TL_stars.TL_starsGiveawayOption.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TL_stars.TL_starsTopupOption.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TLRPC.TL_recentStory.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TL_account.RequirementToContact.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TL_wallet.holderDc.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TLRPC.TL_transcriptionTimestamp.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.TL_username.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TL_bots.BotInfo.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.TL_messageRange.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.TL_channelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.Chat.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.ChannelParticipant.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
