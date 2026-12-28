package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
public final class dhd implements Vector.TLDeserializer {
    public final byte a;

    public dhd(byte b) {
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
        xsc xscVar = null;
        TLObject tLObject9 = null;
        TLObject tLObject10 = null;
        TLObject tLObject11 = null;
        TLObject tLObject12 = null;
        TLObject tLObject13 = null;
        hqb hqbVar = null;
        TLObject tLObject14 = null;
        TLObject tLObject15 = null;
        TLObject tLObject16 = null;
        TLObject tLObject17 = null;
        switch (this.a) {
            case 0:
                if (1398765469 != i) {
                    int i2 = lrc.a;
                } else {
                    tLObject = new TLObject();
                }
                return (lrc) TLObject.TLdeserialize("statsGroupTopInviter", tLObject, inputSerializedData, i, z);
            case 1:
                int i3 = ykc.a;
                if (i != -302797360) {
                    if (i == 32685898) {
                        tLObject17 = new TLObject();
                    }
                } else {
                    tLObject17 = new TLObject();
                }
                return (ykc) TLObject.TLdeserialize("PublicForward", tLObject17, inputSerializedData, i, z);
            case 2:
                return xrc.a(inputSerializedData, i, z);
            case 3:
                return nic.TLdeserialize(inputSerializedData, i, z);
            case 4:
                if (-394605632 != i) {
                    int i4 = r0c.a;
                } else {
                    tLObject16 = new TLObject();
                }
                return (r0c) TLObject.TLdeserialize("foundStory", tLObject16, inputSerializedData, i, z);
            case 5:
                return TL_stories.StoryReaction.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return dsc.a(inputSerializedData, i, z);
            case 7:
                return qzb.a(inputSerializedData, i, z);
            case 8:
                return o0c.a(inputSerializedData, i, z);
            case 9:
                return TL_wallet.nftItem.TLdeserialize(inputSerializedData, i, z);
            case 10:
                if (-1587575533 != i) {
                    int i5 = rsc.a;
                } else {
                    tLObject15 = new TLObject();
                }
                return (rsc) TLObject.TLdeserialize("tonConnectRequest", tLObject15, inputSerializedData, i, z);
            case 11:
                return ssc.a(inputSerializedData, i, z);
            case 12:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            case 13:
                if (-25628980 != i) {
                    int i6 = d2d.a;
                } else {
                    tLObject14 = new TLObject();
                }
                return (d2d) TLObject.TLdeserialize("walletUserAddress", tLObject14, inputSerializedData, i, z);
            case 14:
                if (i != -1720552011) {
                    if (i == -1132882121) {
                        hqbVar = hqb.boolFalse;
                    }
                } else {
                    hqbVar = hqb.boolTrue;
                }
                if (hqbVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "Bool", i, z);
                }
                return hqbVar;
            case 15:
                if (383348795 != i) {
                    int i7 = txb.a;
                } else {
                    tLObject13 = new TLObject();
                }
                return (txb) TLObject.TLdeserialize("contactStatus", tLObject13, inputSerializedData, i, z);
            case 16:
                if (-288727837 != i) {
                    int i8 = oac.a;
                } else {
                    tLObject12 = new TLObject();
                }
                return (oac) TLObject.TLdeserialize("langPackLanguage", tLObject12, inputSerializedData, i, z);
            case 17:
                return g0c.a(inputSerializedData, i, z);
            case 18:
                if (1246753138 != i) {
                    int i9 = elc.a;
                } else {
                    tLObject11 = new TLObject();
                }
                return (elc) TLObject.TLdeserialize("readParticipantDate", tLObject11, inputSerializedData, i, z);
            case 19:
                if (-398136321 != i) {
                    int i10 = rdd.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (rdd) TLObject.TLdeserialize("messages.searchCounter", tLObject10, inputSerializedData, i, z);
            case 20:
                if (2004110666 != i) {
                    int i11 = ayb.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (ayb) TLObject.TLdeserialize("dialogFilterSuggested", tLObject9, inputSerializedData, i, z);
            case 21:
                if (12676885 != i) {
                    int i12 = xsc.a;
                } else {
                    xscVar = new xsc();
                }
                return (xsc) TLObject.TLdeserialize("transcriptionModel", xscVar, inputSerializedData, i, z);
            case 22:
                if (389459662 != i) {
                    int i13 = r1d.a;
                } else {
                    tLObject8 = new TLObject();
                }
                return (r1d) TLObject.TLdeserialize("voipModel", tLObject8, inputSerializedData, i, z);
            case 23:
                if (230847874 != i) {
                    int i14 = chc.a;
                } else {
                    ?? tLObject18 = new TLObject();
                    tLObject18.crypto_currencies = new ArrayList<>();
                    tLObject7 = tLObject18;
                }
                return (chc) TLObject.TLdeserialize("onrampProviderInfo", tLObject7, inputSerializedData, i, z);
            case 24:
                if (629052971 != i) {
                    int i15 = ckc.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (ckc) TLObject.TLdeserialize("premiumGiftCodeOption", tLObject6, inputSerializedData, i, z);
            case 25:
                if (1577421297 != i) {
                    int i16 = lqc.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (lqc) TLObject.TLdeserialize("starsGiftOption", tLObject5, inputSerializedData, i, z);
            case 26:
                if (-1798404822 != i) {
                    int i17 = mqc.a;
                } else {
                    ?? tLObject19 = new TLObject();
                    tLObject19.winners = new ArrayList<>();
                    tLObject4 = tLObject19;
                }
                return (mqc) TLObject.TLdeserialize("starsGiveawayOption", tLObject4, inputSerializedData, i, z);
            case 27:
                if (198776256 != i) {
                    int i18 = uqc.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (uqc) TLObject.TLdeserialize("starsTopupOption", tLObject3, inputSerializedData, i, z);
            case 28:
                return llc.a(inputSerializedData, i, z);
            default:
                int i19 = slc.a;
                if (i != -1258914157) {
                    if (i != -444472087) {
                        if (i == 84580409) {
                            tLObject2 = new TLObject();
                        }
                    } else {
                        tLObject2 = new TLObject();
                    }
                } else {
                    tLObject2 = new TLObject();
                }
                return (slc) TLObject.TLdeserialize("RequirementToContact", tLObject2, inputSerializedData, i, z);
        }
    }
}
