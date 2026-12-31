package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class a3d extends a2d {
    public long chat_id;
    public long user_id;
    public int version;

    @Override
    public final String getName() {
        return "updateChatParticipantDelete";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.chat_id = inputSerializedData.readInt64(z);
        this.user_id = inputSerializedData.readInt64(z);
        this.version = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-483443337);
        outputSerializedData.writeInt64(this.chat_id);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt32(this.version);
    }
}
