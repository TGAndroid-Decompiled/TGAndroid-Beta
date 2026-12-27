package defpackage;

import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
public final class dld implements Vector.TLDeserializer, tz5 {
    public final byte a;

    public dld(byte b) {
        this.a = b;
    }

    public static void a() {
        throw new IllegalStateException();
    }

    public static void b(String str) {
        throw new IllegalStateException(str);
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        l6c l6cVar = null;
        TLObject tLObject = null;
        TLObject tLObject2 = null;
        TLObject tLObject3 = null;
        TLObject tLObject4 = null;
        TLObject tLObject5 = null;
        TLObject tLObject6 = null;
        p3c p3cVar = null;
        switch (this.a) {
            case 0:
                if (-524237339 != i) {
                    int i2 = l6c.a;
                } else {
                    l6cVar = new l6c();
                }
                return (l6c) TLObject.TLdeserialize("pageTableRow", l6cVar, inputSerializedData, i, z);
            case 1:
                switch (i) {
                    case -2093215828:
                        p3cVar = p3c.inlineQueryPeerTypePM;
                        break;
                    case -681130742:
                        p3cVar = p3c.inlineQueryPeerTypeChat;
                        break;
                    case 238759180:
                        p3cVar = p3c.inlineQueryPeerTypeBotPM;
                        break;
                    case 813821341:
                        p3cVar = p3c.inlineQueryPeerTypeSameBotPM;
                        break;
                    case 1589952067:
                        p3cVar = p3c.inlineQueryPeerTypeMegagroup;
                        break;
                    case 1664413338:
                        p3cVar = p3c.inlineQueryPeerTypeBroadcast;
                        break;
                }
                if (p3cVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "InlineQueryPeerType", i, z);
                }
                return p3cVar;
            case 2:
                return TL_keyboard.KeyboardInlineButton.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TLRPC.PhoneConnection.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TLRPC.GroupCallParticipant.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TL_stars.SavedStarGift.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TL_stars.StarsSubscription.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_stars.StarsTransaction.TLdeserialize(inputSerializedData, i, z);
            case 8:
                if (822231244 != i) {
                    int i3 = n1c.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (n1c) TLObject.TLdeserialize("auctionBidLevel", tLObject6, inputSerializedData, i, z);
            case 9:
                return TL_stars.StarGiftAuctionRound.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TL_stars.StarGiftAttribute.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_stars.StarsAmount.TLdeserialize(inputSerializedData, i, z);
            case 12:
                if (1411605001 != i) {
                    int i4 = h9c.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (h9c) TLObject.TLdeserialize("starsGiveawayWinnersOption", tLObject5, inputSerializedData, i, z);
            case 13:
                return TLRPC.MessageMedia.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TL_stars.StarGift.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TL_stars.starGiftAttributeCounter.TLdeserialize(inputSerializedData, i, z);
            case 16:
                if (-1712704739 != i) {
                    int i5 = g9c.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (g9c) TLObject.TLdeserialize("starGiftUpgradePrice", tLObject4, inputSerializedData, i, z);
            case 17:
                return TL_stats.BroadcastRevenueTransaction.TLdeserialize(inputSerializedData, i, z);
            case 18:
                int i6 = a7c.a;
                if (i != -1974989273) {
                    if (i == -419066241) {
                        tLObject3 = new TLObject();
                    }
                } else {
                    tLObject3 = new TLObject();
                }
                return (a7c) TLObject.TLdeserialize("PostInteractionCounters", tLObject3, inputSerializedData, i, z);
            case 19:
                return TL_stories.StoryItem.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TL_stories.PeerStories.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TL_stories.MediaArea.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TL_stories.StoryReaction.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TL_stories.StoryView.TLdeserialize(inputSerializedData, i, z);
            case 24:
                if (-218035014 != i) {
                    int i7 = qqc.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (qqc) TLObject.TLdeserialize("wallet.cardSticker", tLObject2, inputSerializedData, i, z);
            default:
                if (1277096206 != i) {
                    int i8 = uqc.a;
                } else {
                    tLObject = new TLObject();
                }
                return (uqc) TLObject.TLdeserialize("wallet.nftAttribute", tLObject, inputSerializedData, i, z);
        }
    }

    @Override
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        if (!(imageReceiver.n0 instanceof ve4) && !(imageReceiver.W instanceof ve4) && !(imageReceiver.e0 instanceof ve4) && !(imageReceiver.q0 instanceof ve4)) {
            z4 = false;
        } else {
            z4 = true;
        }
        if (!z4) {
            return;
        }
        imageReceiver.r1 = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
    }

    @Override
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override
    public final void N(int i, Drawable drawable) {
    }
}
