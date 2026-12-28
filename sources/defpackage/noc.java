package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class noc extends tnc {
    public static final int constructor = -378127636;
    public int progress;

    @Override
    public String getName() {
        return "sendMessageUploadVideoAction";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.progress = inputSerializedData.readInt32(z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-378127636);
        outputSerializedData.writeInt32(this.progress);
    }
}
