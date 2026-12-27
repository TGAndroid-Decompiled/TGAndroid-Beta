package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.tl.TL_stars;
public final class efc extends x9c {
    public TL_stars.StarsAmount balance;

    @Override
    public final String getName() {
        return "updateStarsBalance";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.balance = TL_stars.StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1317053305);
        this.balance.serializeToStream(outputSerializedData);
    }
}
