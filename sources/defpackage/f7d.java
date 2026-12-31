package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class f7d extends a2d {
    public long gift_id;
    public exc state;

    @Override
    public final String getName() {
        return "updateStarGiftAuctionState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift_id = inputSerializedData.readInt64(z);
        this.state = exc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1222788802);
        outputSerializedData.writeInt64(this.gift_id);
        this.state.serializeToStream(outputSerializedData);
    }
}
