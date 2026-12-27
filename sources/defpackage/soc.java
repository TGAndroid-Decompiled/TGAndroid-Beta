package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class soc extends TLObject {
    public byte[] code;
    public byte[] data;

    @Override
    public final String getName() {
        return "payments.starGiftOnchainOfferTxInitState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.code = inputSerializedData.readByteArray(z);
        this.data = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(148300917);
        outputSerializedData.writeByteArray(this.code);
        outputSerializedData.writeByteArray(this.data);
    }
}
