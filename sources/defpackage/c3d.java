package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class c3d extends a2d {
    public rsb participants;

    @Override
    public final String getName() {
        return "updateChatParticipants";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.participants = rsb.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(125178264);
        this.participants.serializeToStream(outputSerializedData);
    }
}
