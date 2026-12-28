package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class f5c extends c5c {
    public p5c peer;
    public int top_msg_id;

    @Override
    public final String getName() {
        return "inputNotifyForumTopic";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = p5c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.top_msg_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1548122514);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.top_msg_id);
    }
}
