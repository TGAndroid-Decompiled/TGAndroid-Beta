package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stars;
public final class cfc extends x9c {
    public long gift_id;
    public TL_stars.StarGiftAuctionState state;

    @Override
    public final String getName() {
        return "updateStarGiftAuctionState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift_id = inputSerializedData.readInt64(z);
        this.state = TL_stars.StarGiftAuctionState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1222788802);
        outputSerializedData.writeInt64(this.gift_id);
        this.state.serializeToStream(outputSerializedData);
    }
}
