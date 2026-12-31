package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public class f0c extends c0c {
    public int msg_id;
    public h4c peer;

    @Override
    public final String getName() {
        return "inputChannelFromMessage";
    }

    @Override
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = h4c.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.msg_id = inputSerializedData.readInt32(z);
        this.channel_id = inputSerializedData.readInt64(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1536380829);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.msg_id);
        outputSerializedData.writeInt64(this.channel_id);
    }
}
