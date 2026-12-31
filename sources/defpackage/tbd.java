package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class tbd extends pbd {
    public boolean buyer;
    public String counterparty_address;
    private int flags;
    public String offer_address;
    public long price;
    public long service_fee;

    @Override
    public final String getName() {
        return "walletOnchainGiftActionOfferAccept";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.buyer = TLObject.hasFlag(readInt32, 1);
        this.offer_address = inputSerializedData.readString(z);
        this.counterparty_address = inputSerializedData.readString(z);
        this.price = inputSerializedData.readInt64(z);
        this.service_fee = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-187298232);
        int flag = TLObject.setFlag(this.flags, 1, this.buyer);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeString(this.offer_address);
        outputSerializedData.writeString(this.counterparty_address);
        outputSerializedData.writeInt64(this.price);
        outputSerializedData.writeInt64(this.service_fee);
    }
}
