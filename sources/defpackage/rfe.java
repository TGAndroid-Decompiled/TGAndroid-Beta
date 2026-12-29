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
public final class rfe implements Vector.TLDeserializer, fu5, NativeLifecycleLock.NativeDisposer, re {
    public final byte a;

    public rfe(byte b) {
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
        if (!(imageReceiver.n0 instanceof hb4) && !(imageReceiver.W instanceof hb4) && !(imageReceiver.e0 instanceof hb4) && !(imageReceiver.q0 instanceof hb4)) {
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
        g4c g4cVar = null;
        jkc jkcVar = null;
        TLObject tLObject5 = null;
        switch (this.a) {
            case 0:
                return tsb.a(inputSerializedData, i, z);
            case 1:
                return TL_iv.PageBlock.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TLRPC.Photo.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TL_keyboard.PageButton.TLdeserialize(inputSerializedData, i, z);
            case 4:
                int i2 = zjc.a;
                switch (i) {
                    case -1188055347:
                        tLObject = new TLObject();
                        break;
                    case 635466748:
                        tLObject = new akc();
                        break;
                    case 794323004:
                        tLObject = new TLObject();
                        break;
                    case 1674209194:
                        tLObject = new akc();
                        break;
                }
                return (zjc) TLObject.TLdeserialize("PageListItem", tLObject, inputSerializedData, i, z);
            case 5:
                return ekc.TLdeserialize(inputSerializedData, i, z);
            case 6:
                if (-1282352120 != i) {
                    int i3 = hkc.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (hkc) TLObject.TLdeserialize("pageRelatedArticle", tLObject5, inputSerializedData, i, z);
            case 7:
                if (-524237339 != i) {
                    int i4 = jkc.a;
                } else {
                    jkcVar = new jkc();
                }
                return (jkc) TLObject.TLdeserialize("pageTableRow", jkcVar, inputSerializedData, i, z);
            case 8:
                switch (i) {
                    case -2093215828:
                        g4cVar = g4c.inlineQueryPeerTypePM;
                        break;
                    case -681130742:
                        g4cVar = g4c.inlineQueryPeerTypeChat;
                        break;
                    case 238759180:
                        g4cVar = g4c.inlineQueryPeerTypeBotPM;
                        break;
                    case 813821341:
                        g4cVar = g4c.inlineQueryPeerTypeSameBotPM;
                        break;
                    case 1589952067:
                        g4cVar = g4c.inlineQueryPeerTypeMegagroup;
                        break;
                    case 1664413338:
                        g4cVar = g4c.inlineQueryPeerTypeBroadcast;
                        break;
                }
                if (g4cVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "InlineQueryPeerType", i, z);
                }
                return g4cVar;
            case 9:
                return TL_keyboard.KeyboardInlineButton.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return itc.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_stars.StarsTransaction.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return xrc.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TL_stars.StarsAmount.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TLRPC.MessageMedia.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TL_stars.StarGift.TLdeserialize(inputSerializedData, i, z);
            case 16:
                if (783398488 != i) {
                    int i5 = yrc.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (yrc) TLObject.TLdeserialize("starGiftAttributeCounter", tLObject4, inputSerializedData, i, z);
            case 17:
                return TL_stats.BroadcastRevenueTransaction.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TL_stories.StoryItem.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return mdc.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return cnc.a(inputSerializedData, i, z);
            case 21:
                return ruc.a(inputSerializedData, i, z);
            case 22:
                if (-218035014 != i) {
                    int i6 = tld.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (tld) TLObject.TLdeserialize("wallet.cardSticker", tLObject3, inputSerializedData, i, z);
            default:
                if (1277096206 != i) {
                    int i7 = xld.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (xld) TLObject.TLdeserialize("wallet.nftAttribute", tLObject2, inputSerializedData, i, z);
        }
    }

    @Override
    public final void dispose(long j) {
        TimestampAligner.lambda$dispose$1(j);
    }

    @Override
    public final void u(ze zeVar, int i) {
        zeVar.dismiss();
    }

    @Override
    public final void p(ImageReceiver imageReceiver) {
    }

    @Override
    public final void J(int i, Drawable drawable) {
    }
}
