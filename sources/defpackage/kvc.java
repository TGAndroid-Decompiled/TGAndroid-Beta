package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class kvc extends uuc {
    public static final int constructor = -212740181;
    public int progress;

    @Override
    public String getName() {
        return "sendMessageUploadAudioAction";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.progress = inputSerializedData.readInt32(z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-212740181);
        outputSerializedData.writeInt32(this.progress);
    }
}
