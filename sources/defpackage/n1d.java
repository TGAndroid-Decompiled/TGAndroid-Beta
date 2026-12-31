package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class n1d extends m1d {
    @Override
    public final String getName() {
        return "todoCompletion";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt32(z);
        this.completed_by = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(572241380);
        outputSerializedData.writeInt32(this.id);
        this.completed_by.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
    }
}
