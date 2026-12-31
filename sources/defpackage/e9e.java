package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class e9e extends TLMethod {
    public final byte a;

    public e9e(byte b) {
        this.a = b;
    }

    @Override
    public final TLObject deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tLObject;
        TLObject tLObject2;
        TLObject tLObject3;
        psd psdVar;
        TLObject tLObject4;
        TLObject tLObject5;
        TLObject tLObject6;
        TLObject tLObject7;
        switch (this.a) {
            case 0:
                return g8d.a(inputSerializedData, i, z);
            case 1:
                if (1135897376 != i) {
                    tLObject = null;
                } else {
                    tLObject = new TLObject();
                }
                return (pub) TLObject.TLdeserialize("defaultHistoryTTL", tLObject, inputSerializedData, i, z);
            case 2:
                if (718878489 != i) {
                    tLObject2 = null;
                } else {
                    ?? tLObject8 = new TLObject();
                    tLObject8.filters = new ArrayList<>();
                    tLObject2 = tLObject8;
                }
                return (emd) TLObject.TLdeserialize("messages.dialogFilters", tLObject2, inputSerializedData, i, z);
            case 3:
                return kmd.a(inputSerializedData, i, z);
            case 4:
                return g8d.a(inputSerializedData, i, z);
            case 5:
                if (-1144199998 != i) {
                    tLObject3 = null;
                } else {
                    ?? tLObject9 = new TLObject();
                    tLObject9.rates = new ArrayList<>();
                    tLObject3 = tLObject9;
                }
                return (dqd) TLObject.TLdeserialize("payments.currencyRates", tLObject3, inputSerializedData, i, z);
            case 6:
                return nub.a(inputSerializedData, i, z);
            case 7:
                if (-1696454430 != i) {
                    psdVar = null;
                } else {
                    psdVar = new psd();
                }
                return (psd) TLObject.TLdeserialize("premium.myBoosts", psdVar, inputSerializedData, i, z);
            case 8:
                return g8d.a(inputSerializedData, i, z);
            case 9:
                return vld.a(inputSerializedData, i, z);
            case 10:
                if (428373505 != i) {
                    tLObject4 = null;
                } else {
                    tLObject4 = new TLObject();
                }
                return (ptd) TLObject.TLdeserialize("toncenter.streamingUrl", tLObject4, inputSerializedData, i, z);
            case 11:
                return ztd.a(inputSerializedData, i, z);
            case 12:
                if (-1108800883 != i) {
                    tLObject5 = null;
                } else {
                    tLObject5 = new TLObject();
                }
                return (tud) TLObject.TLdeserialize("wallet.existingBalance", tLObject5, inputSerializedData, i, z);
            case 13:
                return g8d.a(inputSerializedData, i, z);
            case 14:
                if (-1713105145 != i) {
                    tLObject6 = null;
                } else {
                    tLObject6 = new TLObject();
                }
                return (yud) TLObject.TLdeserialize("wallet.proofChallenge", tLObject6, inputSerializedData, i, z);
            case 15:
                return avd.a(inputSerializedData, i, z);
            case 16:
                return acd.a(inputSerializedData, i, z);
            default:
                if (236939414 != i) {
                    tLObject7 = null;
                } else {
                    ?? tLObject10 = new TLObject();
                    tLObject10.sessions = new ArrayList<>();
                    tLObject7 = tLObject10;
                }
                return (gvd) TLObject.TLdeserialize("wallet.tonConnectSessions", tLObject7, inputSerializedData, i, z);
        }
    }

    @Override
    public final String getName() {
        switch (this.a) {
            case 0:
                return "messages.getAllDrafts";
            case 1:
                return "messages.getDefaultHistoryTTL";
            case 2:
                return "messages.getDialogFilters";
            case 3:
                return "messages.getEmojiGameInfo";
            case 4:
                return "messages.getPaidReactionPrivacy";
            case 5:
                return "payments.getCurrencyRates";
            case 6:
                return "phone.getCallConfig";
            case 7:
                return "premium.getMyBoosts";
            case 8:
                return "stories.getAllReadPeerStories";
            case 9:
                return "stories.getChatsToSend";
            case 10:
                return "toncenter.getStreamingUrl";
            case 11:
                return "updates.getState";
            case 12:
                return "wallet.getExistingWaltBalance";
            case 13:
                return "wallet.getGaslessInfo";
            case 14:
                return "wallet.getProofChallenge";
            case 15:
                return "wallet.getStakingInfo";
            case 16:
                return "wallet.getState";
            default:
                return "wallet.tonConnectGetSessions";
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        switch (this.a) {
            case 0:
                outputSerializedData.writeInt32(1782549861);
                return;
            case 1:
                outputSerializedData.writeInt32(1703637384);
                return;
            case 2:
                outputSerializedData.writeInt32(-271283063);
                return;
            case 3:
                outputSerializedData.writeInt32(-75592537);
                return;
            case 4:
                outputSerializedData.writeInt32(1193563562);
                return;
            case 5:
                outputSerializedData.writeInt32(-749108248);
                return;
            case 6:
                outputSerializedData.writeInt32(1430593449);
                return;
            case 7:
                outputSerializedData.writeInt32(199719754);
                return;
            case 8:
                outputSerializedData.writeInt32(-1688541191);
                return;
            case 9:
                outputSerializedData.writeInt32(-1519744160);
                return;
            case 10:
                outputSerializedData.writeInt32(-844143673);
                return;
            case 11:
                outputSerializedData.writeInt32(-304838614);
                return;
            case 12:
                outputSerializedData.writeInt32(1763656544);
                return;
            case 13:
                outputSerializedData.writeInt32(1949167777);
                return;
            case 14:
                outputSerializedData.writeInt32(539354775);
                return;
            case 15:
                outputSerializedData.writeInt32(-1487040261);
                return;
            case 16:
                outputSerializedData.writeInt32(-1417432262);
                return;
            default:
                outputSerializedData.writeInt32(-1476414098);
                return;
        }
    }
}
