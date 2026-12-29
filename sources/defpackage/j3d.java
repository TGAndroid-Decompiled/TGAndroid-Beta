package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public class j3d extends h3d {
    int flags;

    @Override
    public final String getName() {
        return "userStatusLastMonth";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int readInt32 = inputSerializedData.readInt32(z);
        this.flags = readInt32;
        this.by_me = TLObject.hasFlag(readInt32, 1);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1703516023);
        int flag = TLObject.setFlag(this.flags, 1, this.by_me);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
    }
}
