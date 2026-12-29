package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class s9c extends k9c {
    @Override
    public final String getName() {
        return "inputReplyToMonoForum";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.monoforum_peer_id = g8c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1775660101);
        this.monoforum_peer_id.serializeToStream(outputSerializedData);
    }
}
