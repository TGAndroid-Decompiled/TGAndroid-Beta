package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class f3c extends d3c {
    public TLRPC.Message message;

    @Override
    public final String getName() {
        return "feedItemMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.message = TLRPC.Message.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(2121511845);
        this.message.serializeToStream(outputSerializedData);
    }
}
