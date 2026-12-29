package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
public final class bgd implements Vector.TLDeserializer {
    public final byte a;

    public bgd(byte b) {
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
        qrc qrcVar = null;
        TLObject tLObject9 = null;
        TLObject tLObject10 = null;
        TLObject tLObject11 = null;
        TLObject tLObject12 = null;
        TLObject tLObject13 = null;
        TLObject tLObject14 = null;
        TLObject tLObject15 = null;
        TLObject tLObject16 = null;
        TLObject tLObject17 = null;
        TLObject tLObject18 = null;
        TLObject tLObject19 = null;
        TLObject tLObject20 = null;
        switch (this.a) {
            case 0:
                return roc.a(inputSerializedData, i, z);
            case 1:
                if (-881854424 != i) {
                    int i2 = uoc.a;
                } else {
                    tLObject = new TLObject();
                }
                return (uoc) TLObject.TLdeserialize("savedReactionTag", tLObject, inputSerializedData, i, z);
            case 2:
                if (-911191137 != i) {
                    int i3 = epc.a;
                } else {
                    tLObject20 = new TLObject();
                }
                return (epc) TLObject.TLdeserialize("searchResultsCalendarPeriod", tLObject20, inputSerializedData, i, z);
            case 3:
                if (2137295719 != i) {
                    int i4 = fpc.a;
                } else {
                    tLObject19 = new TLObject();
                }
                return (fpc) TLObject.TLdeserialize("searchResultPosition", tLObject19, inputSerializedData, i, z);
            case 4:
                if (2109703795 != i) {
                    int i5 = trc.a;
                } else {
                    ?? tLObject21 = new TLObject();
                    tLObject21.entities = new ArrayList<>();
                    tLObject18 = tLObject21;
                }
                return (trc) TLObject.TLdeserialize("sponsoredMessage", tLObject18, inputSerializedData, i, z);
            case 5:
                return qoc.a(inputSerializedData, i, z);
            case 6:
                return TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, i, z);
            case 7:
                int i6 = eic.a;
                if (i != -1228133028) {
                    if (i != 1177089766) {
                        if (i == 1959634180) {
                            tLObject17 = new TLObject();
                        }
                    } else {
                        ?? tLObject22 = new TLObject();
                        tLObject22.options = new ArrayList<>();
                        tLObject17 = tLObject22;
                    }
                } else {
                    tLObject17 = new TLObject();
                }
                return (eic) TLObject.TLdeserialize("MessagePeerVote", tLObject17, inputSerializedData, i, z);
            case 8:
                if (-177732982 != i) {
                    int i7 = msb.a;
                } else {
                    tLObject16 = new TLObject();
                }
                return (msb) TLObject.TLdeserialize("bankCardOpenUrl", tLObject16, inputSerializedData, i, z);
            case 9:
                if (429997937 != i) {
                    int i8 = yzb.a;
                } else {
                    tLObject15 = new TLObject();
                }
                return (yzb) TLObject.TLdeserialize("connectedBotStarRef", tLObject15, inputSerializedData, i, z);
            case 10:
                if (819557436 != i) {
                    int i9 = c0c.a;
                } else {
                    tLObject14 = new TLObject();
                }
                return (c0c) TLObject.TLdeserialize("currencyRate", tLObject14, inputSerializedData, i, z);
            case 11:
                if (-1996951013 != i) {
                    int i10 = rkc.a;
                } else {
                    tLObject13 = new TLObject();
                }
                return (rkc) TLObject.TLdeserialize("paymentFormMethod", tLObject13, inputSerializedData, i, z);
            case 12:
                if (-842892769 != i) {
                    int i11 = tkc.a;
                } else {
                    tLObject12 = new TLObject();
                }
                return (tkc) TLObject.TLdeserialize("paymentSavedCredentialsCard", tLObject12, inputSerializedData, i, z);
            case 13:
                return voc.TLdeserialize(inputSerializedData, i, z);
            case 14:
                if (-753154979 != i) {
                    int i12 = wrc.a;
                } else {
                    tLObject11 = new TLObject();
                }
                return (wrc) TLObject.TLdeserialize("starGiftActiveAuctionState", tLObject11, inputSerializedData, i, z);
            case 15:
                if (1118831432 != i) {
                    int i13 = rsc.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (rsc) TLObject.TLdeserialize("starGiftAuctionAcquiredGift", tLObject10, inputSerializedData, i, z);
            case 16:
                return atc.a(inputSerializedData, i, z);
            case 17:
                return oid.a(inputSerializedData, i, z);
            case 18:
                if (-1712704739 != i) {
                    int i14 = btc.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (btc) TLObject.TLdeserialize("starGiftUpgradePrice", tLObject9, inputSerializedData, i, z);
            case 19:
                return ctc.a(inputSerializedData, i, z);
            case 20:
                if (-1239335713 != i) {
                    int i15 = qrc.a;
                } else {
                    qrcVar = new qrc();
                }
                return (qrc) TLObject.TLdeserialize("shippingOption", qrcVar, inputSerializedData, i, z);
            case 21:
                return TL_phone.groupCallDonor.TLdeserialize(inputSerializedData, i, z);
            case 22:
                if (-2132064081 != i) {
                    int i16 = z3c.a;
                } else {
                    tLObject8 = new TLObject();
                }
                return (z3c) TLObject.TLdeserialize("groupCallStreamChannel", tLObject8, inputSerializedData, i, z);
            case 23:
                return TL_stories.Boost.TLdeserialize(inputSerializedData, i, z);
            case 24:
                int i17 = ymc.a;
                if (i != -1700956192) {
                    if (i == -1303143084) {
                        tLObject7 = new TLObject();
                    }
                } else {
                    tLObject7 = new TLObject();
                }
                return (ymc) TLObject.TLdeserialize("PrepaidGiveaway", tLObject7, inputSerializedData, i, z);
            case 25:
                if (-1001897636 != i) {
                    int i18 = fjc.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (fjc) TLObject.TLdeserialize("myBoost", tLObject6, inputSerializedData, i, z);
            case 26:
                int i19 = rmc.a;
                if (i != -1974989273) {
                    if (i == -419066241) {
                        tLObject5 = new TLObject();
                    }
                } else {
                    tLObject5 = new TLObject();
                }
                return (rmc) TLObject.TLdeserialize("PostInteractionCounters", tLObject5, inputSerializedData, i, z);
            case 27:
                if (-1660637285 != i) {
                    int i20 = euc.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (euc) TLObject.TLdeserialize("statsGroupTopPoster", tLObject4, inputSerializedData, i, z);
            case 28:
                if (-682079097 != i) {
                    int i21 = cuc.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (cuc) TLObject.TLdeserialize("statsGroupTopAdmin", tLObject3, inputSerializedData, i, z);
            default:
                if (1398765469 != i) {
                    int i22 = duc.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (duc) TLObject.TLdeserialize("statsGroupTopInviter", tLObject2, inputSerializedData, i, z);
        }
    }
}
