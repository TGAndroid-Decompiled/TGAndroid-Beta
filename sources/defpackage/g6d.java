package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class g6d extends r5d {
    public i5d authorization;

    @Override
    public final String getName() {
        return "auth.sentCodeSuccess";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.authorization = i5d.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(596704836);
        this.authorization.serializeToStream(outputSerializedData);
    }
}
