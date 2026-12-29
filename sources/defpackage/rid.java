package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class rid extends pid {
    public long amount;
    private int flags;
    public boolean gasless_available;
    public String nft_address;
    public byte[] payload;

    @Override
    public final String getName() {
        return "payments.starGiftOnchainSalePayload";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.gasless_available = TLObject.hasFlag(readInt32, 1);
        this.nft_address = inputSerializedData.readString(z);
        this.amount = inputSerializedData.readInt64(z);
        this.payload = inputSerializedData.readByteArray(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1024677616);
        int flag = TLObject.setFlag(this.flags, 1, this.gasless_available);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.nft_address);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeByteArray(this.payload);
    }
}
