package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class pyb extends lyb {
    @Override
    public final String getName() {
        return "chatInvitePeek";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat = bxb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.expires = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1634294960);
        this.chat.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.expires);
    }
}
