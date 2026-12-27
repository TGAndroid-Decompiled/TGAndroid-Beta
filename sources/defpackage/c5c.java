package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class c5c extends b5c {
    public long gift_id;

    @Override
    public final String getName() {
        return "inputStarGiftAuction";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(48327832);
        outputSerializedData.writeInt64(this.gift_id);
    }
}
