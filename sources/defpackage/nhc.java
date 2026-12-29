package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stars;
public final class nhc extends aec {
    public TL_stars.StarsAmount price;

    @Override
    public final String getName() {
        return "messageActionSuggestedPostSuccess";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.price = TL_stars.StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1780625559);
        this.price.serializeToStream(outputSerializedData);
    }
}
