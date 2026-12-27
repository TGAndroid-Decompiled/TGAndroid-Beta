package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
public final class fjc implements Vector.TLDeserializer {
    public final byte a;

    public fjc(byte b) {
        this.a = b;
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        TLObject tLObject2 = null;
        TLObject tLObject3 = null;
        TLObject tLObject4 = null;
        TLObject tLObject5 = null;
        TLObject tLObject6 = null;
        TLObject tLObject7 = null;
        TLObject tLObject8 = null;
        TLObject tLObject9 = null;
        switch (this.a) {
            case 0:
                return TLRPC.TL_contact.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TLRPC.TL_sponsoredPeer.TLdeserialize(inputSerializedData, i, z);
            case 2:
                if (-75283823 != i) {
                    int i2 = v9c.a;
                } else {
                    ?? tLObject10 = new TLObject();
                    tLObject10.peers = new ArrayList<>();
                    tLObject = tLObject10;
                }
                return (v9c) TLObject.TLdeserialize("topPeerCategoryPeers", tLObject, inputSerializedData, i, z);
            case 3:
                if (-1310347068 != i) {
                    int i3 = wjc.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (wjc) TLObject.TLdeserialize("feed.hiddenChannel", tLObject9, inputSerializedData, i, z);
            case 4:
                return TLRPC.TL_help_country.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TLRPC.TL_help_peerColorOption.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TLRPC.RecentMeUrl.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TLRPC.StickerSetCovered.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TLRPC.TL_availableReaction.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.TL_chatAdminWithInvites.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TLRPC.TL_chatInviteImporter.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TLRPC.DialogFilter.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TLRPC.ExportedChatInvite.TLdeserialize(inputSerializedData, i, z);
            case 13:
                if (1653379620 != i) {
                    int i4 = a6c.a;
                } else {
                    tLObject8 = new TLObject();
                }
                return (a6c) TLObject.TLdeserialize("missingInvitee", tLObject8, inputSerializedData, i, z);
            case 14:
                return TLRPC.TL_messageViews.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TLRPC.savedDialog.TLdeserialize(inputSerializedData, i, z);
            case 16:
                if (-911191137 != i) {
                    int i5 = s7c.a;
                } else {
                    tLObject7 = new TLObject();
                }
                return (s7c) TLObject.TLdeserialize("searchResultsCalendarPeriod", tLObject7, inputSerializedData, i, z);
            case 17:
                if (2137295719 != i) {
                    int i6 = t7c.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (t7c) TLObject.TLdeserialize("searchResultPosition", tLObject6, inputSerializedData, i, z);
            case 18:
                return r7c.a(inputSerializedData, i, z);
            case 19:
                if (-177732982 != i) {
                    int i7 = o1c.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (o1c) TLObject.TLdeserialize("bankCardOpenUrl", tLObject5, inputSerializedData, i, z);
            case 20:
                if (429997937 != i) {
                    int i8 = j2c.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (j2c) TLObject.TLdeserialize("connectedBotStarRef", tLObject4, inputSerializedData, i, z);
            case 21:
                return TL_wallet.currencyRate.TLdeserialize(inputSerializedData, i, z);
            case 22:
                if (-753154979 != i) {
                    int i9 = y8c.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (y8c) TLObject.TLdeserialize("starGiftActiveAuctionState", tLObject3, inputSerializedData, i, z);
            case 23:
                return TL_stars.TL_StarGiftAuctionAcquiredGift.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TL_stars.TL_starGiftCollection.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return toc.a(inputSerializedData, i, z);
            case 26:
                return TL_payments.starRefProgram.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_phone.groupCallDonor.TLdeserialize(inputSerializedData, i, z);
            case 28:
                if (-2132064081 != i) {
                    int i10 = m3c.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (m3c) TLObject.TLdeserialize("groupCallStreamChannel", tLObject2, inputSerializedData, i, z);
            default:
                return TL_stories.Boost.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
