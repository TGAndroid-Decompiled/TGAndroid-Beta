package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;
public final class nkb implements Vector.TLDeserializer {
    public final byte a;

    public nkb(byte b) {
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
        zyb zybVar = null;
        TLObject tLObject7 = null;
        TLObject tLObject8 = null;
        TLObject tLObject9 = null;
        TLObject tLObject10 = null;
        switch (this.a) {
            case 0:
                if (1165423600 != i) {
                    int i2 = pkb.a;
                } else {
                    tLObject = new TLObject();
                }
                return (pkb) TLObject.TLdeserialize("attachMenuBotIconColor", tLObject, inputSerializedData, i, z);
            case 1:
                return mkb.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return nlb.a(inputSerializedData, i, z);
            case 3:
                return z1d.a(inputSerializedData, i, z);
            case 4:
                if (302717625 != i) {
                    int i3 = qnb.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (qnb) TLObject.TLdeserialize("businessWeeklyOpen", tLObject10, inputSerializedData, i, z);
            case 5:
                if (1981030077 != i) {
                    int i4 = eub.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (eub) TLObject.TLdeserialize("communityPeer", tLObject9, inputSerializedData, i, z);
            case 6:
                return qqc.a(inputSerializedData, i, z);
            case 7:
                return d1d.TLdeserialize(inputSerializedData, i, z);
            case 8:
                if (414687501 != i) {
                    int i5 = oub.a;
                } else {
                    tLObject8 = new TLObject();
                }
                return (oub) TLObject.TLdeserialize("dcOption", tLObject8, inputSerializedData, i, z);
            case 9:
                return h4c.a(inputSerializedData, i, z);
            case 10:
                int i6 = kwb.a;
                if (i != -709641735) {
                    if (i == 594408994) {
                        ?? tLObject11 = new TLObject();
                        tLObject11.emoticons = new ArrayList<>();
                        tLObject7 = tLObject11;
                    }
                } else {
                    ?? tLObject12 = new TLObject();
                    tLObject12.emoticons = new ArrayList<>();
                    tLObject7 = tLObject12;
                }
                return (kwb) TLObject.TLdeserialize("EmojiKeyword", tLObject7, inputSerializedData, i, z);
            case 11:
                return fac.TLdeserialize(inputSerializedData, i, z);
            case 12:
                if (-592373577 != i) {
                    int i7 = zyb.a;
                } else {
                    zybVar = new zyb();
                }
                return (zyb) TLObject.TLdeserialize("groupCallParticipantVideoSourceGroup", zybVar, inputSerializedData, i, z);
            case 13:
                return w7c.a(inputSerializedData, i, z);
            case 14:
                return v2c.a(inputSerializedData, i, z);
            case 15:
                return c1c.a(inputSerializedData, i, z);
            case 16:
                return w4c.a(inputSerializedData, i, z);
            case 17:
                return c6c.a(inputSerializedData, i, z);
            case 18:
                if (619505180 != i) {
                    int i8 = h6c.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (h6c) TLObject.TLdeserialize("inputSimBindDiagnosticSubscription", tLObject6, inputSerializedData, i, z);
            case 19:
                if (2062611199 != i) {
                    int i9 = k6c.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (k6c) TLObject.TLdeserialize("inputSimSlot", tLObject5, inputSerializedData, i, z);
            case 20:
                return i9c.a(inputSerializedData, i, z);
            case 21:
                return u8c.a(inputSerializedData, i, z);
            case 22:
                if (-1059185703 != i) {
                    int i10 = t8c.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (t8c) TLObject.TLdeserialize("jsonObjectValue", tLObject4, inputSerializedData, i, z);
            case 23:
                return TL_keyboard.KeyboardButton.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return l9c.a(inputSerializedData, i, z);
            case 25:
                return suc.a(inputSerializedData, i, z);
            case 26:
                if (-878074577 != i) {
                    int i11 = p1d.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (p1d) TLObject.TLdeserialize("todoItem", tLObject3, inputSerializedData, i, z);
            case 27:
                return gfc.a(inputSerializedData, i, z);
            case 28:
                int i12 = m1d.a;
                if (i != 572241380) {
                    if (i == 1287725239) {
                        tLObject2 = new TLObject();
                    }
                } else {
                    tLObject2 = new TLObject();
                }
                return (m1d) TLObject.TLdeserialize("TodoCompletion", tLObject2, inputSerializedData, i, z);
            default:
                return rgc.TLdeserialize(inputSerializedData, i, z);
        }
    }
}
