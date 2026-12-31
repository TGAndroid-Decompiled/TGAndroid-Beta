package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class drd extends TLObject {
    public long amount;
    public String nft_address;
    public byte[] payload;

    @Override
    public final String getName() {
        return "payments.starGiftDepositPayload";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.nft_address = inputSerializedData.readString(z);
        this.payload = inputSerializedData.readByteArray(z);
        this.amount = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1918612715);
        outputSerializedData.writeString(this.nft_address);
        outputSerializedData.writeByteArray(this.payload);
        outputSerializedData.writeInt64(this.amount);
    }
}
