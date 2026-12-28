package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
public final class exc extends zsc {
    public long broadcast_id;
    public int broadcast_post;
    public long channel_id;
    private int flags;
    public int read_max_id;
    public int top_msg_id;

    @Override
    public final String getName() {
        return "updateReadChannelDiscussionInbox";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.channel_id = inputSerializedData.readInt64(z);
        this.top_msg_id = inputSerializedData.readInt32(z);
        this.read_max_id = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.broadcast_id = inputSerializedData.readInt64(z);
            this.broadcast_post = inputSerializedData.readInt32(z);
        }
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-693004986);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt64(this.channel_id);
        outputSerializedData.writeInt32(this.top_msg_id);
        outputSerializedData.writeInt32(this.read_max_id);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.broadcast_id);
            outputSerializedData.writeInt32(this.broadcast_post);
        }
    }
}
