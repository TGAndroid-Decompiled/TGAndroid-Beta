package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class f5d extends a2d {
    public cxb message;
    public int qts;

    @Override
    public final String getName() {
        return "updateNewEncryptedMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.message = cxb.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.qts = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(314359194);
        this.message.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.qts);
    }
}
