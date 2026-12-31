package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class n5d extends a2d {
    public pmc privacy;

    @Override
    public final String getName() {
        return "updatePaidReactionPrivacy";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.privacy = pmc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1955438642);
        this.privacy.serializeToStream(outputSerializedData);
    }
}
