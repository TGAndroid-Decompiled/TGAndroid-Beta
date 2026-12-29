package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class fvc extends evc {
    public static final int constructor = 572241380;

    @Override
    public String getName() {
        return "todoCompletion";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readInt32(z);
        this.completed_by = ukc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(572241380);
        outputSerializedData.writeInt32(this.id);
        this.completed_by.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
    }
}
