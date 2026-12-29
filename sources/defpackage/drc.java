package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class drc extends lqc {
    public static final int constructor = -774682074;
    public int progress;

    @Override
    public String getName() {
        return "sendMessageUploadPhotoAction";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.progress = inputSerializedData.readInt32(z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-774682074);
        outputSerializedData.writeInt32(this.progress);
    }
}
