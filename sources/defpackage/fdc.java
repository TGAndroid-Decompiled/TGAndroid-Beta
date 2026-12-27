package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class fdc extends x9c {
    public i7c quick_reply;

    @Override
    public final String getName() {
        return "updateNewQuickReply";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.quick_reply = i7c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-180508905);
        this.quick_reply.serializeToStream(outputSerializedData);
    }
}
