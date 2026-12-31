package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class gcd extends dcd {
    public pbd action;

    @Override
    public final String getName() {
        return "walletTransactionPeerOnchainGift";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        TLObject tLObject;
        int readInt32 = inputSerializedData.readInt32(z);
        switch (readInt32) {
            case -1710739570:
                tLObject = new TLObject();
                break;
            case -978823956:
                tLObject = new TLObject();
                break;
            case -628781360:
                tLObject = new TLObject();
                break;
            case -451948018:
                tLObject = new TLObject();
                break;
            case -187298232:
                tLObject = new TLObject();
                break;
            case -114117331:
                tLObject = new TLObject();
                break;
            case 1208637885:
                tLObject = new TLObject();
                break;
            case 1707653005:
                tLObject = new TLObject();
                break;
            default:
                tLObject = null;
                break;
        }
        pbd pbdVar = (pbd) TLObject.TLdeserialize("WalletOnchainGiftAction", tLObject, inputSerializedData, readInt32, z);
        this.action = pbdVar;
        this.address = nz7.a(pbdVar);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1257549816);
        this.action.serializeToStream(outputSerializedData);
    }
}
