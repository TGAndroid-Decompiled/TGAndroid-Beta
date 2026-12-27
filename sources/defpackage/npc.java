package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
public final class npc implements Vector.TLDeserializer {
    public final byte a;

    public npc(byte b) {
        this.a = b;
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        TLObject tLObject2 = null;
        TLObject tLObject3 = null;
        w9c w9cVar = null;
        TLObject tLObject4 = null;
        TLObject tLObject5 = null;
        TLObject tLObject6 = null;
        switch (this.a) {
            case 0:
                return TL_stories.PrepaidGiveaway.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TL_stories.TL_myBoost.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TL_stats.TL_statsGroupTopPoster.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TL_stats.TL_statsGroupTopAdmin.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TL_stats.TL_statsGroupTopInviter.TLdeserialize(inputSerializedData, i, z);
            case 5:
                int i2 = f7c.a;
                if (i != -302797360) {
                    if (i == 32685898) {
                        tLObject = new TLObject();
                    }
                } else {
                    tLObject = new TLObject();
                }
                return (f7c) TLObject.TLdeserialize("PublicForward", tLObject, inputSerializedData, i, z);
            case 6:
                return TL_stories.TL_storyAlbum.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_stories.TL_foundStory.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TL_stories.StoryViews.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.EncryptedMessage.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TL_wallet.nftItem.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_wallet.tonConnectRequest.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TL_wallet.walletUserAddress.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TLRPC.TL_contactStatus.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TLRPC.TL_langPackLanguage.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return c3c.a(inputSerializedData, i, z);
            case 18:
                if (1246753138 != i) {
                    int i3 = k7c.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (k7c) TLObject.TLdeserialize("readParticipantDate", tLObject6, inputSerializedData, i, z);
            case 19:
                if (-398136321 != i) {
                    int i4 = gnc.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (gnc) TLObject.TLdeserialize("messages.searchCounter", tLObject5, inputSerializedData, i, z);
            case 20:
                if (2004110666 != i) {
                    int i5 = n2c.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (n2c) TLObject.TLdeserialize("dialogFilterSuggested", tLObject4, inputSerializedData, i, z);
            case 21:
                if (12676885 != i) {
                    int i6 = w9c.a;
                } else {
                    w9cVar = new w9c();
                }
                return (w9c) TLObject.TLdeserialize("transcriptionModel", w9cVar, inputSerializedData, i, z);
            case 22:
                if (389459662 != i) {
                    int i7 = ngc.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (ngc) TLObject.TLdeserialize("voipModel", tLObject3, inputSerializedData, i, z);
            case 23:
                if (230847874 != i) {
                    int i8 = h6c.a;
                } else {
                    ?? tLObject7 = new TLObject();
                    tLObject7.crypto_currencies = new ArrayList<>();
                    tLObject2 = tLObject7;
                }
                return (h6c) TLObject.TLdeserialize("onrampProviderInfo", tLObject2, inputSerializedData, i, z);
            case 24:
                return TLRPC.TL_premiumGiftCodeOption.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TL_stars.TL_starsGiftOption.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TL_stars.TL_starsGiveawayOption.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_stars.TL_starsTopupOption.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_recentStory.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_account.RequirementToContact.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
