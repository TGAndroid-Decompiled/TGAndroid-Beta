package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class gwc extends TLObject {
    public static final int a = 0;
    public fwc gift;
    public exc state;
    public ixc user_state;

    @Override
    public final String getName() {
        return "starGiftActiveAuctionState";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift = fwc.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.state = exc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.user_state = ixc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-753154979);
        this.gift.serializeToStream(outputSerializedData);
        this.state.serializeToStream(outputSerializedData);
        this.user_state.serializeToStream(outputSerializedData);
    }
}
