package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class g5c extends e5c {
    public TLRPC.InputPhoto id;

    @Override
    public final String getName() {
        return "inputStickeredMediaPhoto";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = TLRPC.InputPhoto.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1251549527);
        this.id.serializeToStream(outputSerializedData);
    }
}
