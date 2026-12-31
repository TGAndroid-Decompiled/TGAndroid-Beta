package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class g7d extends a2d {
    public long gift_id;
    public ixc user_state;

    @Override
    public final String getName() {
        return "updateStarGiftAuctionUserState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift_id = inputSerializedData.readInt64(z);
        this.user_state = ixc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-598150370);
        outputSerializedData.writeInt64(this.gift_id);
        this.user_state.serializeToStream(outputSerializedData);
    }
}
