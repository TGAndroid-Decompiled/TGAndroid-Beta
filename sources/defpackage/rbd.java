package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class rbd extends pbd {
    public int flags;
    public long new_price;
    public long old_price;

    @Override
    public final String getName() {
        return "walletOnchainGiftActionChangePrice";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        if (TLObject.hasFlag(readInt32, 1)) {
            this.old_price = inputSerializedData.readInt64(z);
        }
        this.new_price = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1208637885);
        outputSerializedData.writeInt32(this.flags);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.old_price);
        }
        outputSerializedData.writeInt64(this.new_price);
    }
}
