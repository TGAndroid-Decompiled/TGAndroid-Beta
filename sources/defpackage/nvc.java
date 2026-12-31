package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class nvc extends uuc {
    public static final int constructor = 608050278;
    public int progress;

    @Override
    public String getName() {
        return "sendMessageUploadRoundAction";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.progress = inputSerializedData.readInt32(z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(608050278);
        outputSerializedData.writeInt32(this.progress);
    }
}
