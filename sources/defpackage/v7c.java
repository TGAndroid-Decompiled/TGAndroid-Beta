package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class v7c extends t7c {
    public y4c community;

    @Override
    public final String getName() {
        return "inputNotifyCommunity";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.community = y4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(666573532);
        this.community.serializeToStream(outputSerializedData);
    }
}
