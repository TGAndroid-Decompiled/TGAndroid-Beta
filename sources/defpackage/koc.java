package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class koc extends tnc {
    public static final int constructor = -1441998364;
    public int progress;

    @Override
    public String getName() {
        return "sendMessageUploadDocumentAction";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.progress = inputSerializedData.readInt32(z);
    }

    @Override
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1441998364);
        outputSerializedData.writeInt32(this.progress);
    }
}
