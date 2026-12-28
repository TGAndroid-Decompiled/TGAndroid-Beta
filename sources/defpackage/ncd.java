package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
public final class ncd implements Vector.TLDeserializer {
    public final byte a;

    public ncd(byte b) {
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
        yoc yocVar = null;
        TLObject tLObject8 = null;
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
                if (1163625789 != i) {
                    int i2 = zfc.a;
                } else {
                    tLObject = new TLObject();
                }
                return (zfc) TLObject.TLdeserialize("messageViews", tLObject, inputSerializedData, i, z);
            case 1:
                return zlc.a(inputSerializedData, i, z);
            case 2:
                if (-881854424 != i) {
                    int i3 = cmc.a;
                } else {
                    tLObject20 = new TLObject();
                }
                return (cmc) TLObject.TLdeserialize("savedReactionTag", tLObject20, inputSerializedData, i, z);
            case 3:
                if (-911191137 != i) {
                    int i4 = mmc.a;
                } else {
                    tLObject19 = new TLObject();
                }
                return (mmc) TLObject.TLdeserialize("searchResultsCalendarPeriod", tLObject19, inputSerializedData, i, z);
            case 4:
                if (2137295719 != i) {
                    int i5 = nmc.a;
                } else {
                    tLObject18 = new TLObject();
                }
                return (nmc) TLObject.TLdeserialize("searchResultPosition", tLObject18, inputSerializedData, i, z);
            case 5:
                if (2109703795 != i) {
                    int i6 = bpc.a;
                } else {
                    ?? tLObject21 = new TLObject();
                    tLObject21.entities = new ArrayList<>();
                    tLObject17 = tLObject21;
                }
                return (bpc) TLObject.TLdeserialize("sponsoredMessage", tLObject17, inputSerializedData, i, z);
            case 6:
                return ylc.a(inputSerializedData, i, z);
            case 7:
                return TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, i, z);
            case 8:
                int i7 = mfc.a;
                if (i != -1228133028) {
                    if (i != 1177089766) {
                        if (i == 1959634180) {
                            tLObject16 = new TLObject();
                        }
                    } else {
                        ?? tLObject22 = new TLObject();
                        tLObject22.options = new ArrayList<>();
                        tLObject16 = tLObject22;
                    }
                } else {
                    tLObject16 = new TLObject();
                }
                return (mfc) TLObject.TLdeserialize("MessagePeerVote", tLObject16, inputSerializedData, i, z);
            case 9:
                if (-177732982 != i) {
                    int i8 = eqb.a;
                } else {
                    tLObject15 = new TLObject();
                }
                return (eqb) TLObject.TLdeserialize("bankCardOpenUrl", tLObject15, inputSerializedData, i, z);
            case 10:
                if (429997937 != i) {
                    int i9 = qxb.a;
                } else {
                    tLObject14 = new TLObject();
                }
                return (qxb) TLObject.TLdeserialize("connectedBotStarRef", tLObject14, inputSerializedData, i, z);
            case 11:
                if (819557436 != i) {
                    int i10 = uxb.a;
                } else {
                    tLObject13 = new TLObject();
                }
                return (uxb) TLObject.TLdeserialize("currencyRate", tLObject13, inputSerializedData, i, z);
            case 12:
                if (-1996951013 != i) {
                    int i11 = zhc.a;
                } else {
                    tLObject12 = new TLObject();
                }
                return (zhc) TLObject.TLdeserialize("paymentFormMethod", tLObject12, inputSerializedData, i, z);
            case 13:
                if (-842892769 != i) {
                    int i12 = bic.a;
                } else {
                    tLObject11 = new TLObject();
                }
                return (bic) TLObject.TLdeserialize("paymentSavedCredentialsCard", tLObject11, inputSerializedData, i, z);
            case 14:
                return dmc.TLdeserialize(inputSerializedData, i, z);
            case 15:
                if (-753154979 != i) {
                    int i13 = epc.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (epc) TLObject.TLdeserialize("starGiftActiveAuctionState", tLObject10, inputSerializedData, i, z);
            case 16:
                if (1118831432 != i) {
                    int i14 = zpc.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (zpc) TLObject.TLdeserialize("starGiftAuctionAcquiredGift", tLObject9, inputSerializedData, i, z);
            case 17:
                return iqc.a(inputSerializedData, i, z);
            case 18:
                return ufd.a(inputSerializedData, i, z);
            case 19:
                if (-1712704739 != i) {
                    int i15 = jqc.a;
                } else {
                    tLObject8 = new TLObject();
                }
                return (jqc) TLObject.TLdeserialize("starGiftUpgradePrice", tLObject8, inputSerializedData, i, z);
            case 20:
                return kqc.a(inputSerializedData, i, z);
            case 21:
                if (-1239335713 != i) {
                    int i16 = yoc.a;
                } else {
                    yocVar = new yoc();
                }
                return (yoc) TLObject.TLdeserialize("shippingOption", yocVar, inputSerializedData, i, z);
            case 22:
                return TL_phone.groupCallDonor.TLdeserialize(inputSerializedData, i, z);
            case 23:
                if (-2132064081 != i) {
                    int i17 = i1c.a;
                } else {
                    tLObject7 = new TLObject();
                }
                return (i1c) TLObject.TLdeserialize("groupCallStreamChannel", tLObject7, inputSerializedData, i, z);
            case 24:
                return TL_stories.Boost.TLdeserialize(inputSerializedData, i, z);
            case 25:
                int i18 = gkc.a;
                if (i != -1700956192) {
                    if (i == -1303143084) {
                        tLObject6 = new TLObject();
                    }
                } else {
                    tLObject6 = new TLObject();
                }
                return (gkc) TLObject.TLdeserialize("PrepaidGiveaway", tLObject6, inputSerializedData, i, z);
            case 26:
                if (-1001897636 != i) {
                    int i19 = ngc.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (ngc) TLObject.TLdeserialize("myBoost", tLObject5, inputSerializedData, i, z);
            case 27:
                int i20 = zjc.a;
                if (i != -1974989273) {
                    if (i == -419066241) {
                        tLObject4 = new TLObject();
                    }
                } else {
                    tLObject4 = new TLObject();
                }
                return (zjc) TLObject.TLdeserialize("PostInteractionCounters", tLObject4, inputSerializedData, i, z);
            case 28:
                if (-1660637285 != i) {
                    int i21 = mrc.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (mrc) TLObject.TLdeserialize("statsGroupTopPoster", tLObject3, inputSerializedData, i, z);
            default:
                if (-682079097 != i) {
                    int i22 = krc.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (krc) TLObject.TLdeserialize("statsGroupTopAdmin", tLObject2, inputSerializedData, i, z);
        }
    }
}
