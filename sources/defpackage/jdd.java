package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class jdd extends hdd {
    public int count;

    @Override
    public final String getName() {
        return "messages.savedDialogsNotModified";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1071681560);
        outputSerializedData.writeInt32(this.count);
    }
}
