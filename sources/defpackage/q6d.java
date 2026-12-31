package defpackage;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
public final class q6d extends a2d {
    public long channel_id;
    public int read_max_id;
    public bnc saved_peer_id;

    @Override
    public final String getName() {
        return "updateReadMonoForumOutbox";
    }

    @Override
    public final void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.channel_id = inputSerializedData.readInt64(z);
        this.saved_peer_id = bnc.a(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.read_max_id = inputSerializedData.readInt32(z);
    }

    @Override
    public final void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1532521610);
        outputSerializedData.writeInt64(this.channel_id);
        this.saved_peer_id.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.read_max_id);
    }
}
