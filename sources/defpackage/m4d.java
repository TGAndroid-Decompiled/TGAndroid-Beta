package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class m4d extends a2d {
    public c2c call;
    public vyb message;

    @Override
    public final String getName() {
        return "updateGroupCallMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.call = c2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.message = vyb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-667783411);
        this.call.serializeToStream(outputSerializedData);
        this.message.serializeToStream(outputSerializedData);
    }
}
