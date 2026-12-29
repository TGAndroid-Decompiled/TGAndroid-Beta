package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;
public final class jvb extends mub {
    public TLRPC.Message new_message;
    public TLRPC.Message prev_message;

    @Override
    public final String getName() {
        return "channelAdminLogEventActionEditMessage";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.prev_message = TLRPC.Message.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.new_message = TLRPC.Message.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1889215493);
        this.prev_message.serializeToStream(outputSerializedData);
        this.new_message.serializeToStream(outputSerializedData);
    }
}
