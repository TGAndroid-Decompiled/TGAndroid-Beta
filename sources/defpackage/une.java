package defpackage;

import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;
public final class une implements Vector.TLDeserializer, xq5, NativeLifecycleLock.NativeDisposer, te {
    public final byte a;

    public une(byte b) {
        this.a = b;
    }

    public static void a() {
        throw new IllegalStateException();
    }

    public static void b(String str) {
        throw new IllegalStateException(str);
    }

    public static void c(Throwable th) {
        throw new RuntimeException(th);
    }

    @Override
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        boolean z4;
        if (!(imageReceiver.n0 instanceof g94) && !(imageReceiver.W instanceof g94) && !(imageReceiver.e0 instanceof g94) && !(imageReceiver.q0 instanceof g94)) {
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
        jzb jzbVar = null;
        TLObject tLObject2 = null;
        wkb wkbVar = null;
        switch (this.a) {
            case 0:
                if (-103410961 != i) {
                    int i2 = uud.a;
                } else {
                    tLObject = new TLObject();
                }
                return (uud) TLObject.TLdeserialize("wallet.holderDc", tLObject, inputSerializedData, i, z);
            case 1:
                switch (i) {
                    case -1020528102:
                        wkbVar = wkb.attachMenuPeerTypeBotPM;
                        break;
                    case -247016673:
                        wkbVar = wkb.attachMenuPeerTypePM;
                        break;
                    case 84480319:
                        wkbVar = wkb.attachMenuPeerTypeChat;
                        break;
                    case 2080104188:
                        wkbVar = wkb.attachMenuPeerTypeBroadcast;
                        break;
                    case 2104224014:
                        wkbVar = wkb.attachMenuPeerTypeSameBotPM;
                        break;
                }
                if (wkbVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "AttachMenuPeerType", i, z);
                }
                return wkbVar;
            case 2:
                return okb.a(inputSerializedData, i, z);
            case 3:
                return qlb.a(inputSerializedData, i, z);
            case 4:
                return rrc.a(inputSerializedData, i, z);
            case 5:
                return sad.a(inputSerializedData, i, z);
            case 6:
                return ksb.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return jvb.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TLRPC.PhotoSize.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.Document.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return s8d.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return rqc.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TL_keyboard.KeyboardInlineButtonRow.TLdeserialize(inputSerializedData, i, z);
            case 13:
                if (2002815875 != i) {
                    int i3 = g9c.a;
                } else {
                    ?? tLObject3 = new TLObject();
                    tLObject3.buttons = new ArrayList<>();
                    tLObject2 = tLObject3;
                }
                return (g9c) TLObject.TLdeserialize("keyboardButtonRow", tLObject2, inputSerializedData, i, z);
            case 14:
                return wjc.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TLRPC.Photo.TLdeserialize(inputSerializedData, i, z);
            case 16:
                switch (i) {
                    case -2093215828:
                        jzbVar = jzb.inlineQueryPeerTypePM;
                        break;
                    case -681130742:
                        jzbVar = jzb.inlineQueryPeerTypeChat;
                        break;
                    case 238759180:
                        jzbVar = jzb.inlineQueryPeerTypeBotPM;
                        break;
                    case 813821341:
                        jzbVar = jzb.inlineQueryPeerTypeSameBotPM;
                        break;
                    case 1589952067:
                        jzbVar = jzb.inlineQueryPeerTypeMegagroup;
                        break;
                    case 1664413338:
                        jzbVar = jzb.inlineQueryPeerTypeBroadcast;
                        break;
                }
                if (jzbVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "InlineQueryPeerType", i, z);
                }
                return jzbVar;
            case 17:
                return TL_keyboard.KeyboardInlineButton.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return hwc.a(inputSerializedData, i, z);
            case 19:
                return xxc.a(inputSerializedData, i, z);
            case 20:
                return mfc.TLdeserialize(inputSerializedData, i, z);
            default:
                return e0d.a(inputSerializedData, i, z);
        }
    }

    @Override
    public final void dispose(long j) {
        TimestampAligner.lambda$dispose$1(j);
    }

    @Override
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 27:
                bfVar.dismiss();
                return;
            default:
                bfVar.dismiss();
                return;
        }
    }

    @Override
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override
    public final void t0(int i, Drawable drawable) {
    }
}
