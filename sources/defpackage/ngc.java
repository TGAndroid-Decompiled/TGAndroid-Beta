package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class ngc extends mfc {
    public c2c call;
    public boolean rtmp_stream;

    @Override
    public final String getName() {
        return "messageMediaVideoStream";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.rtmp_stream = TLObject.hasFlag(readInt32, 1);
        this.call = c2c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-899896439);
        int flag = TLObject.setFlag(this.flags, 1, this.rtmp_stream);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        this.call.serializeToStream(outputSerializedData);
    }
}
