package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
public final class ppd implements Vector.TLDeserializer {
    public final byte a;

    public ppd(byte b) {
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
        glb glbVar = null;
        TLObject tLObject9 = null;
        TLObject tLObject10 = null;
        zvc zvcVar = null;
        TLObject tLObject11 = null;
        TLObject tLObject12 = null;
        TLObject tLObject13 = null;
        TLObject tLObject14 = null;
        TLObject tLObject15 = null;
        TLObject tLObject16 = null;
        TLObject tLObject17 = null;
        TLObject tLObject18 = null;
        TLObject tLObject19 = null;
        switch (this.a) {
            case 0:
                return TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, i, z);
            case 1:
                int i2 = ugc.a;
                if (i != -1228133028) {
                    if (i != 1177089766) {
                        if (i == 1959634180) {
                            tLObject = new TLObject();
                        }
                    } else {
                        ?? tLObject20 = new TLObject();
                        tLObject20.options = new ArrayList<>();
                        tLObject = tLObject20;
                    }
                } else {
                    tLObject = new TLObject();
                }
                return (ugc) TLObject.TLdeserialize("MessagePeerVote", tLObject, inputSerializedData, i, z);
            case 2:
                if (-177732982 != i) {
                    int i3 = clb.a;
                } else {
                    tLObject19 = new TLObject();
                }
                return (clb) TLObject.TLdeserialize("bankCardOpenUrl", tLObject19, inputSerializedData, i, z);
            case 3:
                if (429997937 != i) {
                    int i4 = iub.a;
                } else {
                    tLObject18 = new TLObject();
                }
                return (iub) TLObject.TLdeserialize("connectedBotStarRef", tLObject18, inputSerializedData, i, z);
            case 4:
                if (819557436 != i) {
                    int i5 = mub.a;
                } else {
                    tLObject17 = new TLObject();
                }
                return (mub) TLObject.TLdeserialize("currencyRate", tLObject17, inputSerializedData, i, z);
            case 5:
                if (-1996951013 != i) {
                    int i6 = ymc.a;
                } else {
                    tLObject16 = new TLObject();
                }
                return (ymc) TLObject.TLdeserialize("paymentFormMethod", tLObject16, inputSerializedData, i, z);
            case 6:
                if (-842892769 != i) {
                    int i7 = anc.a;
                } else {
                    tLObject15 = new TLObject();
                }
                return (anc) TLObject.TLdeserialize("paymentSavedCredentialsCard", tLObject15, inputSerializedData, i, z);
            case 7:
                return fwc.TLdeserialize(inputSerializedData, i, z);
            case 8:
                if (783398488 != i) {
                    int i8 = iwc.a;
                } else {
                    tLObject14 = new TLObject();
                }
                return (iwc) TLObject.TLdeserialize("starGiftAttributeCounter", tLObject14, inputSerializedData, i, z);
            case 9:
                return etc.TLdeserialize(inputSerializedData, i, z);
            case 10:
                if (-753154979 != i) {
                    int i9 = gwc.a;
                } else {
                    tLObject13 = new TLObject();
                }
                return (gwc) TLObject.TLdeserialize("starGiftActiveAuctionState", tLObject13, inputSerializedData, i, z);
            case 11:
                if (1118831432 != i) {
                    int i10 = bxc.a;
                } else {
                    tLObject12 = new TLObject();
                }
                return (bxc) TLObject.TLdeserialize("starGiftAuctionAcquiredGift", tLObject12, inputSerializedData, i, z);
            case 12:
                return kxc.a(inputSerializedData, i, z);
            case 13:
                return grd.a(inputSerializedData, i, z);
            case 14:
                if (-1712704739 != i) {
                    int i11 = lxc.a;
                } else {
                    tLObject11 = new TLObject();
                }
                return (lxc) TLObject.TLdeserialize("starGiftUpgradePrice", tLObject11, inputSerializedData, i, z);
            case 15:
                return fyc.TLdeserialize(inputSerializedData, i, z);
            case 16:
                return kyc.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return wxc.a(inputSerializedData, i, z);
            case 18:
                if (-1239335713 != i) {
                    int i12 = zvc.a;
                } else {
                    zvcVar = new zvc();
                }
                return (zvc) TLObject.TLdeserialize("shippingOption", zvcVar, inputSerializedData, i, z);
            case 19:
                if (-297595771 != i) {
                    int i13 = uyb.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (uyb) TLObject.TLdeserialize("groupCallDonor", tLObject10, inputSerializedData, i, z);
            case 20:
                if (-2132064081 != i) {
                    int i14 = czb.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (czb) TLObject.TLdeserialize("groupCallStreamChannel", tLObject9, inputSerializedData, i, z);
            case 21:
                int i15 = glb.a;
                if (i != 706514033) {
                    if (i == 1262359766) {
                        glbVar = new glb();
                    }
                } else {
                    glbVar = new glb();
                }
                return (glb) TLObject.TLdeserialize("Boost", glbVar, inputSerializedData, i, z);
            case 22:
                int i16 = upc.a;
                if (i != -1700956192) {
                    if (i == -1303143084) {
                        tLObject8 = new TLObject();
                    }
                } else {
                    tLObject8 = new TLObject();
                }
                return (upc) TLObject.TLdeserialize("PrepaidGiveaway", tLObject8, inputSerializedData, i, z);
            case 23:
                if (-1001897636 != i) {
                    int i17 = djc.a;
                } else {
                    tLObject7 = new TLObject();
                }
                return (djc) TLObject.TLdeserialize("myBoost", tLObject7, inputSerializedData, i, z);
            case 24:
                int i18 = npc.a;
                if (i != -1974989273) {
                    if (i == -419066241) {
                        tLObject6 = new TLObject();
                    }
                } else {
                    tLObject6 = new TLObject();
                }
                return (npc) TLObject.TLdeserialize("PostInteractionCounters", tLObject6, inputSerializedData, i, z);
            case 25:
                if (-1660637285 != i) {
                    int i19 = mzc.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (mzc) TLObject.TLdeserialize("statsGroupTopPoster", tLObject5, inputSerializedData, i, z);
            case 26:
                if (-682079097 != i) {
                    int i20 = kzc.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (kzc) TLObject.TLdeserialize("statsGroupTopAdmin", tLObject4, inputSerializedData, i, z);
            case 27:
                if (1398765469 != i) {
                    int i21 = lzc.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (lzc) TLObject.TLdeserialize("statsGroupTopInviter", tLObject3, inputSerializedData, i, z);
            case 28:
                int i22 = mqc.a;
                if (i != -302797360) {
                    if (i == 32685898) {
                        tLObject2 = new TLObject();
                    }
                } else {
                    tLObject2 = new TLObject();
                }
                return (mqc) TLObject.TLdeserialize("PublicForward", tLObject2, inputSerializedData, i, z);
            default:
                return c0d.a(inputSerializedData, i, z);
        }
    }
}
