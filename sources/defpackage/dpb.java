package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;
public final class dpb implements Vector.TLDeserializer {
    public final byte a;

    public dpb(byte b) {
        this.a = b;
    }

    @Override
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject = null;
        TLObject tLObject2 = null;
        bqc bqcVar = null;
        TLObject tLObject3 = null;
        TLObject tLObject4 = null;
        TLObject tLObject5 = null;
        TLObject tLObject6 = null;
        TLObject tLObject7 = null;
        TLObject tLObject8 = null;
        TLObject tLObject9 = null;
        TLObject tLObject10 = null;
        f1c f1cVar = null;
        TLObject tLObject11 = null;
        TLObject tLObject12 = null;
        TLObject tLObject13 = null;
        TLObject tLObject14 = null;
        switch (this.a) {
            case 1:
                if (1165423600 != i) {
                    int i2 = rpb.a;
                } else {
                    tLObject = new TLObject();
                }
                return (rpb) TLObject.TLdeserialize("attachMenuBotIconColor", tLObject, inputSerializedData, i, z);
            case 2:
                return ppb.TLdeserialize(inputSerializedData, i, z);
            case 3:
                if (302717625 != i) {
                    int i3 = bsb.a;
                } else {
                    tLObject14 = new TLObject();
                }
                return (bsb) TLObject.TLdeserialize("businessWeeklyOpen", tLObject14, inputSerializedData, i, z);
            case 4:
                if (1981030077 != i) {
                    int i4 = mxb.a;
                } else {
                    tLObject13 = new TLObject();
                }
                return (mxb) TLObject.TLdeserialize("communityPeer", tLObject13, inputSerializedData, i, z);
            case 5:
                return TLRPC.Reaction.TLdeserialize(inputSerializedData, i, z);
            case 6:
                if (414687501 != i) {
                    int i5 = wxb.a;
                } else {
                    tLObject12 = new TLObject();
                }
                return (wxb) TLObject.TLdeserialize("dcOption", tLObject12, inputSerializedData, i, z);
            case 7:
                int i6 = ezb.a;
                if (i != -709641735) {
                    if (i == 594408994) {
                        ?? tLObject15 = new TLObject();
                        tLObject15.emoticons = new ArrayList<>();
                        tLObject11 = tLObject15;
                    }
                } else {
                    ?? tLObject16 = new TLObject();
                    tLObject16.emoticons = new ArrayList<>();
                    tLObject11 = tLObject16;
                }
                return (ezb) TLObject.TLdeserialize("EmojiKeyword", tLObject11, inputSerializedData, i, z);
            case 8:
                if (-592373577 != i) {
                    int i7 = f1c.a;
                } else {
                    f1cVar = new f1c();
                }
                return (f1c) TLObject.TLdeserialize("groupCallParticipantVideoSourceGroup", f1cVar, inputSerializedData, i, z);
            case 9:
                return b9c.a(inputSerializedData, i, z);
            case 10:
                return e6c.a(inputSerializedData, i, z);
            case 11:
                return j7c.a(inputSerializedData, i, z);
            case 12:
                if (619505180 != i) {
                    int i8 = o7c.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (o7c) TLObject.TLdeserialize("inputSimBindDiagnosticSubscription", tLObject10, inputSerializedData, i, z);
            case 13:
                if (2062611199 != i) {
                    int i9 = r7c.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (r7c) TLObject.TLdeserialize("inputSimSlot", tLObject9, inputSerializedData, i, z);
            case 14:
                return y9c.a(inputSerializedData, i, z);
            case 15:
                if (-1059185703 != i) {
                    int i10 = x9c.a;
                } else {
                    tLObject8 = new TLObject();
                }
                return (x9c) TLObject.TLdeserialize("jsonObjectValue", tLObject8, inputSerializedData, i, z);
            case 16:
                return TL_keyboard.KeyboardButton.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return pac.a(inputSerializedData, i, z);
            case 18:
                return rnc.a(inputSerializedData, i, z);
            case 19:
                if (-878074577 != i) {
                    int i11 = nsc.a;
                } else {
                    tLObject7 = new TLObject();
                }
                return (nsc) TLObject.TLdeserialize("todoItem", tLObject7, inputSerializedData, i, z);
            case 20:
                return tfc.TLdeserialize(inputSerializedData, i, z);
            case 21:
                if (878078826 != i) {
                    int i12 = qhc.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (qhc) TLObject.TLdeserialize("pageTableCell", tLObject6, inputSerializedData, i, z);
            case 22:
                return ljc.a(inputSerializedData, i, z);
            case 23:
                if (2030298073 != i) {
                    int i13 = yfc.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (yfc) TLObject.TLdeserialize("messageReportOption", tLObject5, inputSerializedData, i, z);
            case 24:
                return bnc.a(inputSerializedData, i, z);
            case 25:
                return qmc.a(inputSerializedData, i, z);
            case 26:
                if (1170331218 != i) {
                    int i14 = qoc.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (qoc) TLObject.TLdeserialize("shareThemeBackdropOption", tLObject4, inputSerializedData, i, z);
            case 27:
                if (822231244 != i) {
                    int i15 = zpb.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (zpb) TLObject.TLdeserialize("auctionBidLevel", tLObject3, inputSerializedData, i, z);
            case 28:
                int i16 = aqc.a;
                if (i != 178266597) {
                    if (i == 984483112) {
                        bqcVar = new bqc((byte) 0);
                    }
                } else {
                    bqcVar = new bqc((byte) 1);
                }
                return (aqc) TLObject.TLdeserialize("StarGiftAuctionRound", bqcVar, inputSerializedData, i, z);
            default:
                if (1411605001 != i) {
                    int i17 = nqc.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (nqc) TLObject.TLdeserialize("starsGiveawayWinnersOption", tLObject2, inputSerializedData, i, z);
        }
    }
}
