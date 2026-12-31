package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
public final class ctd implements Vector.TLDeserializer {
    public final byte a;

    public ctd(byte b) {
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
        y1d y1dVar = null;
        TLObject tLObject9 = null;
        TLObject tLObject10 = null;
        TLObject tLObject11 = null;
        TLObject tLObject12 = null;
        TLObject tLObject13 = null;
        flb flbVar = null;
        TLObject tLObject14 = null;
        TLObject tLObject15 = null;
        TLObject tLObject16 = null;
        TLObject tLObject17 = null;
        TLObject tLObject18 = null;
        switch (this.a) {
            case 0:
                return qnc.TLdeserialize(inputSerializedData, i, z);
            case 1:
                if (-394605632 != i) {
                    int i2 = jyb.a;
                } else {
                    tLObject = new TLObject();
                }
                return (jyb) TLObject.TLdeserialize("foundStory", tLObject, inputSerializedData, i, z);
            case 2:
                int i3 = o0d.a;
                if (i != -1146411453) {
                    if (i != -808644845) {
                        if (i == 1620104917) {
                            tLObject18 = new TLObject();
                        }
                    } else {
                        tLObject18 = new TLObject();
                    }
                } else {
                    tLObject18 = new TLObject();
                }
                return (o0d) TLObject.TLdeserialize("StoryReaction", tLObject18, inputSerializedData, i, z);
            case 3:
                return x0d.a(inputSerializedData, i, z);
            case 4:
                return s0d.a(inputSerializedData, i, z);
            case 5:
                return cxb.a(inputSerializedData, i, z);
            case 6:
                return cyb.a(inputSerializedData, i, z);
            case 7:
                if (-218035014 != i) {
                    int i4 = pud.a;
                } else {
                    tLObject17 = new TLObject();
                }
                return (pud) TLObject.TLdeserialize("wallet.cardSticker", tLObject17, inputSerializedData, i, z);
            case 8:
                if (1277096206 != i) {
                    int i5 = vud.a;
                } else {
                    tLObject16 = new TLObject();
                }
                return (vud) TLObject.TLdeserialize("wallet.nftAttribute", tLObject16, inputSerializedData, i, z);
            case 9:
                return wud.a(inputSerializedData, i, z);
            case 10:
                if (-1587575533 != i) {
                    int i6 = t1d.a;
                } else {
                    tLObject15 = new TLObject();
                }
                return (t1d) TLObject.TLdeserialize("tonConnectRequest", tLObject15, inputSerializedData, i, z);
            case 11:
                return u1d.a(inputSerializedData, i, z);
            case 12:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            case 13:
                if (-25628980 != i) {
                    int i7 = mcd.a;
                } else {
                    tLObject14 = new TLObject();
                }
                return (mcd) TLObject.TLdeserialize("walletUserAddress", tLObject14, inputSerializedData, i, z);
            case 14:
                if (i != -1720552011) {
                    if (i == -1132882121) {
                        flbVar = flb.boolFalse;
                    }
                } else {
                    flbVar = flb.boolTrue;
                }
                if (flbVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "Bool", i, z);
                }
                return flbVar;
            case 15:
                if (383348795 != i) {
                    int i8 = lub.a;
                } else {
                    tLObject13 = new TLObject();
                }
                return (lub) TLObject.TLdeserialize("contactStatus", tLObject13, inputSerializedData, i, z);
            case 16:
                if (-288727837 != i) {
                    int i9 = k9c.a;
                } else {
                    tLObject12 = new TLObject();
                }
                return (k9c) TLObject.TLdeserialize("langPackLanguage", tLObject12, inputSerializedData, i, z);
            case 17:
                return uxb.a(inputSerializedData, i, z);
            case 18:
                if (1246753138 != i) {
                    int i10 = zqc.a;
                } else {
                    tLObject11 = new TLObject();
                }
                return (zqc) TLObject.TLdeserialize("readParticipantDate", tLObject11, inputSerializedData, i, z);
            case 19:
                if (-398136321 != i) {
                    int i11 = uod.a;
                } else {
                    tLObject10 = new TLObject();
                }
                return (uod) TLObject.TLdeserialize("messages.searchCounter", tLObject10, inputSerializedData, i, z);
            case 20:
                if (2004110666 != i) {
                    int i12 = sub.a;
                } else {
                    tLObject9 = new TLObject();
                }
                return (sub) TLObject.TLdeserialize("dialogFilterSuggested", tLObject9, inputSerializedData, i, z);
            case 21:
                if (12676885 != i) {
                    int i13 = y1d.a;
                } else {
                    y1dVar = new y1d();
                }
                return (y1d) TLObject.TLdeserialize("transcriptionModel", y1dVar, inputSerializedData, i, z);
            case 22:
                if (389459662 != i) {
                    int i14 = hbd.a;
                } else {
                    tLObject8 = new TLObject();
                }
                return (hbd) TLObject.TLdeserialize("voipModel", tLObject8, inputSerializedData, i, z);
            case 23:
                if (230847874 != i) {
                    int i15 = sjc.a;
                } else {
                    ?? tLObject19 = new TLObject();
                    tLObject19.crypto_currencies = new ArrayList<>();
                    tLObject7 = tLObject19;
                }
                return (sjc) TLObject.TLdeserialize("onrampProviderInfo", tLObject7, inputSerializedData, i, z);
            case 24:
                if (629052971 != i) {
                    int i16 = qpc.a;
                } else {
                    tLObject6 = new TLObject();
                }
                return (qpc) TLObject.TLdeserialize("premiumGiftCodeOption", tLObject6, inputSerializedData, i, z);
            case 25:
                if (1577421297 != i) {
                    int i17 = ayc.a;
                } else {
                    tLObject5 = new TLObject();
                }
                return (ayc) TLObject.TLdeserialize("starsGiftOption", tLObject5, inputSerializedData, i, z);
            case 26:
                if (-1798404822 != i) {
                    int i18 = byc.a;
                } else {
                    ?? tLObject20 = new TLObject();
                    tLObject20.winners = new ArrayList<>();
                    tLObject4 = tLObject20;
                }
                return (byc) TLObject.TLdeserialize("starsGiveawayOption", tLObject4, inputSerializedData, i, z);
            case 27:
                if (198776256 != i) {
                    int i19 = jyc.a;
                } else {
                    tLObject3 = new TLObject();
                }
                return (jyc) TLObject.TLdeserialize("starsTopupOption", tLObject3, inputSerializedData, i, z);
            case 28:
                return grc.a(inputSerializedData, i, z);
            default:
                int i20 = nrc.a;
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
                return (nrc) TLObject.TLdeserialize("RequirementToContact", tLObject2, inputSerializedData, i, z);
        }
    }
}
