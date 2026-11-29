package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_communities;
public final class lkb implements Vector.TLDeserializer {
    public final byte a;

    public lkb(byte b) {
        this.a = b;
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 0:
                return TLRPC.TL_topPeer.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TLRPC.Update.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TLRPC.EncryptedMessage.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TLRPC.TL_fileHash.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TLRPC.TL_premiumGiftOption.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TLRPC.WebPageAttribute.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TL_account.Passkey.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_account.TL_businessWeeklyOpen.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TLRPC.EmojiStatus.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.Theme.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TLRPC.WallPaper.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_account.WebDomainException.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TLRPC.ChatTheme.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TLRPC.TL_secureValue.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TLRPC.SecureValueError.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TLRPC.TL_authorization.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TL_account.TL_businessChatLink.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TL_account.TL_connectedBot.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TL_account.TL_contactBirthday.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TL_account.RequirementToContact.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TLRPC.PrivacyRule.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.TL_webAuthorization.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TL_agent.agentModel.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TL_agent.agentProvider.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TL_agent.providerKey.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TL_aicompose.AiComposeTone.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TLRPC.BotCommand.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_bots.botPreviewMedia.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TL_chatlists.TL_exportedChatlistInvite.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_communities.CommunityPeerRequest.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
