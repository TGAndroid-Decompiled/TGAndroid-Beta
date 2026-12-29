package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
public final class akd implements Vector.TLDeserializer {
    public final byte a;

    public akd(byte b) {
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
        pvc pvcVar = null;
        TLObject tLObject10 = null;
        TLObject tLObject11 = null;
        TLObject tLObject12 = null;
        TLObject tLObject13 = null;
        TLObject tLObject14 = null;
        psb psbVar = null;
        TLObject tLObject15 = null;
        TLObject tLObject16 = null;
        TLObject tLObject17 = null;
        switch (this.a) {
            case 0:
                int i2 = qnc.a;
                if (i != -302797360) {
                    if (i == 32685898) {
                        tLObject = new TLObject();
                    }
                } else {
                    tLObject = new TLObject();
                }
                return (qnc) TLObject.TLdeserialize("PublicForward", tLObject, inputSerializedData, i, z);
            case 1:
                return puc.a(inputSerializedData, i, z);
            case 2:
                return flc.TLdeserialize(inputSerializedData, i, z);
            case 3:
                if (-394605632 != i) {
                    int i3 = i3c.a;
                } else {
                    tLObject17 = new TLObject();
                }
                return (i3c) TLObject.TLdeserialize("foundStory", tLObject17, inputSerializedData, i, z);
            case 4:
                return TL_stories.StoryReaction.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return vuc.a(inputSerializedData, i, z);
            case 6:
                return h2c.a(inputSerializedData, i, z);
            case 7:
                return f3c.a(inputSerializedData, i, z);
            case 8:
                return TL_wallet.nftItem.TLdeserialize(inputSerializedData, i, z);
            case 9:
                if (-1587575533 != i) {
                    int i4 = kvc.a;
                } else {
                    tLObject16 = new TLObject();
                }
                return (kvc) TLObject.TLdeserialize("tonConnectRequest", tLObject16, inputSerializedData, i, z);
            case 10:
                return lvc.a(inputSerializedData, i, z);
            case 11:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            case 12:
                if (-25628980 != i) {
                    int i5 = x4d.a;
                } else {
                    tLObject15 = new TLObject();
                }
                return (x4d) TLObject.TLdeserialize("walletUserAddress", tLObject15, inputSerializedData, i, z);
            case 13:
                if (i != -1720552011) {
                    if (i == -1132882121) {
                        psbVar = psb.boolFalse;
                    }
                } else {
                    psbVar = psb.boolTrue;
                }
                if (psbVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "Bool", i, z);
                }
                return psbVar;
            case 14:
                if (383348795 != i) {
                    int i6 = b0c.a;
                } else {
                    tLObject14 = new TLObject();
                }
                return (b0c) TLObject.TLdeserialize("contactStatus", tLObject14, inputSerializedData, i, z);
            case 15:
                if (-288727837 != i) {
                    int i7 = fdc.a;
                } else {
                    tLObject13 = new TLObject();
                }
                return (fdc) TLObject.TLdeserialize("langPackLanguage", tLObject13, inputSerializedData, i, z);
            case 16:
                return x2c.a(inputSerializedData, i, z);
            case 17:
                if (1246753138 != i) {
                    int i8 = wnc.a;
                } else {
                    tLObject12 = new TLObject();
                }
                return (wnc) TLObject.TLdeserialize("readParticipantDate", tLObject12, inputSerializedData, i, z);
            case 18:
                if (-398136321 != i) {
                    int i9 = lgd.a;
                } else {
                    tLObject11 = new TLObject();
                }
                return (lgd) TLObject.TLdeserialize("messages.searchCounter", tLObject11, inputSerializedData, i, z);
            case 19:
                if (2004110666 != i) {
                    int i10 = i0c.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (i0c) TLObject.TLdeserialize("dialogFilterSuggested", tLObject10, inputSerializedData, i, z);
            case 20:
                if (12676885 != i) {
                    int i11 = pvc.a;
                } else {
                    pvcVar = new pvc();
                }
                return (pvc) TLObject.TLdeserialize("transcriptionModel", pvcVar, inputSerializedData, i, z);
            case 21:
                if (389459662 != i) {
                    int i12 = l4d.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (l4d) TLObject.TLdeserialize("voipModel", tLObject9, inputSerializedData, i, z);
            case 22:
                if (230847874 != i) {
                    int i13 = ujc.a;
                } else {
                    ?? tLObject18 = new TLObject();
                    tLObject18.crypto_currencies = new ArrayList<>();
                    tLObject8 = tLObject18;
                }
                return (ujc) TLObject.TLdeserialize("onrampProviderInfo", tLObject8, inputSerializedData, i, z);
            case 23:
                if (629052971 != i) {
                    int i14 = umc.a;
                } else {
                    tLObject7 = new TLObject();
                }
                return (umc) TLObject.TLdeserialize("premiumGiftCodeOption", tLObject7, inputSerializedData, i, z);
            case 24:
                if (1577421297 != i) {
                    int i15 = dtc.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (dtc) TLObject.TLdeserialize("starsGiftOption", tLObject6, inputSerializedData, i, z);
            case 25:
                if (-1798404822 != i) {
                    int i16 = etc.a;
                } else {
                    ?? tLObject19 = new TLObject();
                    tLObject19.winners = new ArrayList<>();
                    tLObject5 = tLObject19;
                }
                return (etc) TLObject.TLdeserialize("starsGiveawayOption", tLObject5, inputSerializedData, i, z);
            case 26:
                if (198776256 != i) {
                    int i17 = mtc.a;
                } else {
                    tLObject4 = new TLObject();
                }
                return (mtc) TLObject.TLdeserialize("starsTopupOption", tLObject4, inputSerializedData, i, z);
            case 27:
                return doc.a(inputSerializedData, i, z);
            case 28:
                int i18 = koc.a;
                if (i != -1258914157) {
                    if (i != -444472087) {
                        if (i == 84580409) {
                            tLObject3 = new TLObject();
                        }
                    } else {
                        tLObject3 = new TLObject();
                    }
                } else {
                    tLObject3 = new TLObject();
                }
                return (koc) TLObject.TLdeserialize("RequirementToContact", tLObject3, inputSerializedData, i, z);
            default:
                if (-103410961 != i) {
                    int i19 = wld.a;
                } else {
                    tLObject2 = new TLObject();
                }
                return (wld) TLObject.TLdeserialize("wallet.holderDc", tLObject2, inputSerializedData, i, z);
        }
    }
}
