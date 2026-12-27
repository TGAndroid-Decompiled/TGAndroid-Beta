package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stars;
public final class dfc extends x9c {
    public long gift_id;
    public TL_stars.TL_StarGiftAuctionUserState user_state;

    @Override
    public final String getName() {
        return "updateStarGiftAuctionUserState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift_id = inputSerializedData.readInt64(z);
        this.user_state = TL_stars.TL_StarGiftAuctionUserState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-598150370);
        outputSerializedData.writeInt64(this.gift_id);
        this.user_state.serializeToStream(outputSerializedData);
    }
}
