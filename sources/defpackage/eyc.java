package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class eyc extends rvc {
    public y6c call;
    public s3c message;

    @Override
    public final String getName() {
        return "updateGroupCallMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = y6c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.message = s3c.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-667783411);
        this.call.serializeToStream(outputSerializedData);
        this.message.serializeToStream(outputSerializedData);
    }
}
