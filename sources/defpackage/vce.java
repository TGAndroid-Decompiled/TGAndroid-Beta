package defpackage;

import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;
public final class vce implements Vector.TLDeserializer, du5, NativeLifecycleLock.NativeDisposer {
    public final byte a;

    public vce(byte b) {
        this.a = b;
    }

    public static void a() {
        throw new IllegalStateException();
    }

    public static void b(String str) {
        throw new IllegalStateException(str);
    }

    @Override
    public final void A(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        if (!(imageReceiver.n0 instanceof gb4) && !(imageReceiver.W instanceof gb4) && !(imageReceiver.e0 instanceof gb4) && !(imageReceiver.q0 instanceof gb4)) {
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
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        TLObject tLObject2 = null;
        TLObject tLObject3 = null;
        TLObject tLObject4 = null;
        p1c p1cVar = null;
        rhc rhcVar = null;
        TLObject tLObject5 = null;
        switch (this.a) {
            case 0:
                return TLRPC.TL_premiumGiftOption.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return lqb.a(inputSerializedData, i, z);
            case 2:
                return TL_iv.PageBlock.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TLRPC.Photo.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TL_keyboard.PageButton.TLdeserialize(inputSerializedData, i, z);
            case 5:
                int i2 = hhc.a;
                switch (i) {
                    case -1188055347:
                        tLObject = new TLObject();
                        break;
                    case 635466748:
                        tLObject = new ihc();
                        break;
                    case 794323004:
                        tLObject = new TLObject();
                        break;
                    case 1674209194:
                        tLObject = new ihc();
                        break;
                }
                return (hhc) TLObject.TLdeserialize("PageListItem", tLObject, inputSerializedData, i, z);
            case 6:
                return mhc.TLdeserialize(inputSerializedData, i, z);
            case 7:
                if (-1282352120 != i) {
                    int i3 = phc.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (phc) TLObject.TLdeserialize("pageRelatedArticle", tLObject5, inputSerializedData, i, z);
            case 8:
                if (-524237339 != i) {
                    int i4 = rhc.a;
                } else {
                    rhcVar = new rhc();
                }
                return (rhc) TLObject.TLdeserialize("pageTableRow", rhcVar, inputSerializedData, i, z);
            case 9:
                switch (i) {
                    case -2093215828:
                        p1cVar = p1c.inlineQueryPeerTypePM;
                        break;
                    case -681130742:
                        p1cVar = p1c.inlineQueryPeerTypeChat;
                        break;
                    case 238759180:
                        p1cVar = p1c.inlineQueryPeerTypeBotPM;
                        break;
                    case 813821341:
                        p1cVar = p1c.inlineQueryPeerTypeSameBotPM;
                        break;
                    case 1589952067:
                        p1cVar = p1c.inlineQueryPeerTypeMegagroup;
                        break;
                    case 1664413338:
                        p1cVar = p1c.inlineQueryPeerTypeBroadcast;
                        break;
                }
                if (p1cVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "InlineQueryPeerType", i, z);
                }
                return p1cVar;
            case 10:
                return TL_keyboard.KeyboardInlineButton.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return qqc.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TL_stars.StarsTransaction.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return fpc.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TL_stars.StarsAmount.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TLRPC.MessageMedia.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return TL_stars.StarGift.TLdeserialize(inputSerializedData, i, z);
            case 17:
                if (783398488 != i) {
                    int i5 = gpc.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (gpc) TLObject.TLdeserialize("starGiftAttributeCounter", tLObject4, inputSerializedData, i, z);
            case 18:
                return TL_stats.BroadcastRevenueTransaction.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TL_stories.StoryItem.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return uac.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return kkc.a(inputSerializedData, i, z);
            case 22:
                return zrc.a(inputSerializedData, i, z);
            case 23:
                if (-218035014 != i) {
                    int i6 = zid.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (zid) TLObject.TLdeserialize("wallet.cardSticker", tLObject3, inputSerializedData, i, z);
            default:
                if (1277096206 != i) {
                    int i7 = djd.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (djd) TLObject.TLdeserialize("wallet.nftAttribute", tLObject2, inputSerializedData, i, z);
        }
    }

    @Override
    public final void dispose(long j) {
        TimestampAligner.lambda$dispose$1(j);
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }
}
