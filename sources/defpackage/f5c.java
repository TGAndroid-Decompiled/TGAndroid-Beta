package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class f5c extends e5c {
    public TLRPC.InputDocument id;

    @Override
    public final String getName() {
        return "inputStickeredMediaDocument";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = TLRPC.InputDocument.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(70813275);
        this.id.serializeToStream(outputSerializedData);
    }
}
